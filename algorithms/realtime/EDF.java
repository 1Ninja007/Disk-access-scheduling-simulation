package algorithms.realtime;

import services.Drive;
import repositories.SimulationRequest;

import java.util.ArrayList;
import java.util.Comparator;

public class EDF extends Drive {
    private final int deadlineRange;

    public EDF(int blocksNumber, int head, ArrayList<SimulationRequest> requests, int deadlineRange) {
        super(blocksNumber, head, requests);
        this.deadlineRange = deadlineRange;
    }

    @Override
    protected int locateTarget() {
        if(arrivedRequests.isEmpty()) return -1;

        if(realTimeRequestsToHandle > 0) {
            arrivedRequests.sort(Comparator.comparingInt(r -> {
                if(r.isRealTime()) {
                    return r.getDeadline();
                }
                return deadlineRange;
            }));
        }
        else {
            arrivedRequests.sort(Comparator.comparingInt(SimulationRequest::getArrivalTime));
        }

        return arrivedRequests.getFirst().getBlockNumber();
    }

    @Override
    protected void handleIfMet() {}
}
