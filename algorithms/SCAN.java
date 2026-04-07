package algorithms;

import services.Drive;
import repositories.SimulationRequest;

import java.util.ArrayList;

public class SCAN extends Drive {
    private int currentDirection;

    public SCAN(int blocksNumber, int head, ArrayList<SimulationRequest> requests, int currentDirection) {
        super(blocksNumber, head, requests);
        this.currentDirection = currentDirection;
    }

    @Override
    protected int locateTarget() {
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
        arrivedRequests.removeIf(r -> head == r.getBlockNumber());
    }
}
