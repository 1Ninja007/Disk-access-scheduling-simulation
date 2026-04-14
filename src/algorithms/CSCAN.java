package algorithms;

import services.Drive;
import repositories.SimulationRequest;

import java.util.ArrayList;

public class CSCAN extends Drive {
    public CSCAN(int blocksNumber, int head, ArrayList<SimulationRequest> requests) {
        super(blocksNumber, head, requests);
        handleIfMet = true;
    }

    @Override
    protected int locateTarget() {
        if(head == numberOfBlocks) {
            head = 1;
            totalHeadMovement++;
        }

        return numberOfBlocks;
    }
}
