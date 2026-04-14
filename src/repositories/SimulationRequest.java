package repositories;

public class SimulationRequest {
    protected int arrivalTime;
    protected int blockNumber;
    protected int deadline;
    protected boolean isRealTime;
    protected boolean handled;

    public SimulationRequest(int arrivalTime, int blockNumber, int deadline, boolean isRealTime) {
        this.arrivalTime = arrivalTime;
        this.blockNumber = blockNumber;
        this.deadline = deadline;
        this.isRealTime = isRealTime;
        this.handled = false;
    }

    public SimulationRequest(SimulationRequest r) {
        this.arrivalTime = r.arrivalTime;
        this.blockNumber = r.blockNumber;
        this.deadline = r.deadline;
        this.isRealTime = r.isRealTime;
        this.handled = false;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public int getBlockNumber() {
        return blockNumber;
    }

    public int getDeadline() {
        return deadline;
    }

    public boolean isRealTime() {
        return isRealTime;
    }

    public void setDeadline(int deadline) {
        this.deadline = deadline;
    }

    public void setIsRealTime(boolean isRealTime) {
        this.isRealTime = isRealTime;
    }

    public boolean isHandled() {
        return handled;
    }

    public void setHandled(boolean handled) {
        this.handled = handled;
    }
}
