package algorithms.realtime;

import algorithms.FCFS;
import services.Drive;
import repositories.SimulationRequest;

import java.util.ArrayList;
import java.util.Comparator;

public class EDF extends FCFS {
    private final int deadlineRange;

    public EDF(int blocksNumber, int head, ArrayList<SimulationRequest> requests, int deadlineRange) {
        super(blocksNumber, head, requests);
        this.deadlineRange = deadlineRange;
        handleIfMet = false;
    }

    @Override
    public int locateTarget() {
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

        return super.locateTarget();
    }
}
