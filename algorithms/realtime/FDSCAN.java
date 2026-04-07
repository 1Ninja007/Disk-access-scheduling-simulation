package algorithms.realtime;

import services.Drive;
import repositories.SimulationRequest;

import java.util.ArrayList;
import java.util.Comparator;

public class FDSCAN extends Drive {
    private int currentDirection;

    public FDSCAN(int blocksNumber, int head, ArrayList<SimulationRequest> requests, int currentDirection) {
        super(blocksNumber, head, requests);
        this.currentDirection = currentDirection;
    }

    @Override
    protected int locateTarget() {
        if(realTimeRequestsToHandle > 0) {
            int idx = 0;

            while(idx < arrivedRequests.size()) {
                if(arrivedRequests.get(idx).isRealTime() && arrivedRequests.get(idx).getDeadline() <= Math.abs(arrivedRequests.get(idx).getBlockNumber() - head + currentTime)) {
                    realTimeRequestsToHandle--;
                    arrivedRequests.remove(idx);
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
        }

        if(head == 1) {
            currentDirection = numberOfBlocks;
        }
        else if(head == numberOfBlocks) {
            currentDirection = 1;
        }

        return currentDirection;
    }

    @Override
    protected void handleIfMet() {
        handleCurrent();
    }
}
