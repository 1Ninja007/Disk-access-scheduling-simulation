package algorithms;

import services.Drive;
import repositories.SimulationRequest;

import java.util.ArrayList;

public class FCFS extends Drive {
    public FCFS(int blocksNumber, int head, ArrayList<SimulationRequest> requests) {
        super(blocksNumber, head, requests);
    }

    @Override
    protected int locateTarget() {
        if(arrivedRequests.isEmpty()) return -1;

        return arrivedRequests.getFirst().getBlockNumber();
    }

    @Override
    protected void handleIfMet() {}
}
