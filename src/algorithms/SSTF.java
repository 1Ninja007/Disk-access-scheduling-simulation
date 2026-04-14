package algorithms;

import services.Drive;
import repositories.SimulationRequest;

import java.util.ArrayList;
import java.util.Comparator;

public class SSTF extends Drive {
    public SSTF(int blocksNumber, int head, ArrayList<SimulationRequest> requests) {
        super(blocksNumber, head, requests);
        handleIfMet = false;
    }

    @Override
    protected int locateTarget() {
        if(arrivedRequests.isEmpty()) return -1;

        arrivedRequests.sort(
                Comparator.comparingInt(r -> Math.abs(r.getBlockNumber() - head))
        );

        return arrivedRequests.getFirst().getBlockNumber();
    }
}
