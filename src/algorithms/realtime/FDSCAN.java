package algorithms.realtime;

import algorithms.SCAN;
import repositories.SimulationRequest;

import java.util.ArrayList;
import java.util.Comparator;

public class FDSCAN extends SCAN {
    public FDSCAN(int blocksNumber, int head, ArrayList<SimulationRequest> requests, int currentDirection) {
        super(blocksNumber, head, requests, currentDirection);
        handleIfMet = true;
    }

    @Override
    public int locateTarget() {
        if(realTimeRequestsToHandle > 0) {
            int idx = 0;

            while(idx < arrivedRequests.size()) {
                if(arrivedRequests.get(idx).isRealTime() && arrivedRequests.get(idx).getDeadline() <= Math.abs(arrivedRequests.get(idx).getBlockNumber() - head + currentTime)) {
                    realTimeRequestsToHandle--;
                    arrivedRequests.remove(idx);
                    missed++;
                }
                else {
                    idx++;
                }
            }

            arrivedRequests.sort(Comparator.comparingInt(r -> {
                if(r.isRealTime()) {
                    return r.getDeadline();
                }

                return numberOfBlocks;
            }));

            if(!arrivedRequests.isEmpty()) {
                return arrivedRequests.getFirst().getBlockNumber();
            }

            return -1;
        }

        return super.locateTarget();
    }
}
