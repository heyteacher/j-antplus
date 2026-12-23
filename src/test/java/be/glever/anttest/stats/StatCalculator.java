package be.glever.anttest.stats;

import be.glever.antplus.hrm.datapage.main.HrmDataPage04PreviousHeartBeatEvent;
import be.glever.util.logging.Log;

import java.util.ArrayList;
import java.util.List;

/**
 * for fun. push antmessages and retrieve some stats after the push.
 */
public class StatCalculator {
    public static final long HEARTBEAT_ROLLOVER = 64000;
    public static final long HEARTBEAT_ROLLOVER_IN_MILLIS = 62500; // 1000 * (HEARTBEAT_ROLLOVER / 1024);
    private static final Log LOG = Log.getLogger(StatCalculator.class);
    private final List<HrmDataPage04PreviousHeartBeatEvent> heartBeats = new ArrayList<>();

    private static boolean isNewHeartBeatEventTime(HrmDataPage04PreviousHeartBeatEvent page) {
        return page.getPreviousHeartBeatEventTime() < page.getHeartBeatEventTime();
    }

    public StatSummary push(HrmDataPage04PreviousHeartBeatEvent dataPage) {
        if (isNewHeartBeatEventTime(dataPage)) {
            heartBeats.add(dataPage);
        }
        return createStatSummary();
    }

    private StatSummary createStatSummary() {
        StatSummary statSummary = new StatSummary();
        statSummary.setLastHeartBeat(heartBeats.getLast());

        final int listSize = 500;
        List<HrmDataPage04PreviousHeartBeatEvent> periodHeartBeats = getLast(heartBeats, listSize);

        double meanRr = calcMeanRr(periodHeartBeats);
        double standardDeviationDelta = calcStdDevRr(periodHeartBeats, meanRr);
        double rmssd = calcRmssd(periodHeartBeats);
        double meanHeartRate = periodHeartBeats.stream()
                .mapToDouble(page -> page == null ? 0 : page.getComputedHeartRateInBpm())
                .average().orElse(0);

        // List<HrmDataPage4PreviousHeartBeatEvent> rmssdPeriod = getLast(heartBeats,
        // listSize);
        // double meanRr = calcMeanRr(rmssdPeriod);
        // double standardDeviationDelta = calcStdDevRr(rmssdPeriod, meanRr);
        // double rmssd = calcRmssd(rmssdPeriod);

        statSummary.setMeanRr(meanRr);
        statSummary.setStdDevRr(standardDeviationDelta);
        statSummary.setRmssd(rmssd);
        statSummary.setMeanHeartRate(meanHeartRate);

        LOG.debug(statSummary::toString);
        return statSummary;
    }

    private List<HrmDataPage04PreviousHeartBeatEvent> getLast(List<HrmDataPage04PreviousHeartBeatEvent> heartBeats,
            int slice) {
        return heartBeats.size() < slice ? heartBeats
                : heartBeats.subList(heartBeats.size() - slice, heartBeats.size());
    }

    private double calcStdDevRr(List<HrmDataPage04PreviousHeartBeatEvent> periodHeartBeats, double meanDelta) {
        return periodHeartBeats.stream()
                .mapToDouble(page -> Math.abs(meanDelta - (calcRr(page))))
                .average()
                .orElse(0);
    }

    private double calcMeanRr(List<HrmDataPage04PreviousHeartBeatEvent> periodHeartBeats) {
        return periodHeartBeats.stream()
                .mapToDouble(this::calcRr)
                .average()
                .orElse(0);
    }

    private double calcRr(HrmDataPage04PreviousHeartBeatEvent page) {
        double curTime = page.getHeartBeatEventTime();
        double prevTime = page.getPreviousHeartBeatEventTime();
        if (curTime < prevTime) {
            curTime += HEARTBEAT_ROLLOVER;
        }
        return curTime - prevTime;
    }

    private double calcRmssd(List<HrmDataPage04PreviousHeartBeatEvent> periodHeartBeats) {
        double squareSuccessiveDiffs = 0;
        int size = periodHeartBeats.size() - 1;
        for (int i = 0; i < size; i++) {
            double prevRr = calcRr(periodHeartBeats.get(i));
            double curRr = calcRr(periodHeartBeats.get(i + 1));
            squareSuccessiveDiffs += Math.pow(curRr - prevRr, 2);
        }
        double meanSquareSuccessiveDiffs = squareSuccessiveDiffs / size;
        return Math.sqrt(meanSquareSuccessiveDiffs);
    }
}
