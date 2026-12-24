class NeedForSpeed {
    
    private int carSpeed;
    private int batteryDrainage;
    private int drivenDistance = 0;
    private int percentage = 100;
    
    NeedForSpeed(int speed, int batteryDrain) {
        this.carSpeed = speed;
        this.batteryDrainage = batteryDrain;
    }

    public boolean batteryDrained() {
        return percentage < batteryDrainage;
    }

    public int distanceDriven() {
        return drivenDistance;
    }

    public void drive() {
        if (!batteryDrained()) {
            drivenDistance = drivenDistance + carSpeed;
            percentage -= batteryDrainage;
        }
    }

    public static NeedForSpeed nitro() {
        return new NeedForSpeed(50, 4);
    }

    public int getSpeed() {
        return carSpeed;
    }

    public int getBatteryDrainage() {
        return batteryDrainage;
    }
}

class RaceTrack {

    private int trackDistance;
    
    RaceTrack(int distance) {
        this.trackDistance = distance;
    }

    public boolean canFinishRace(NeedForSpeed car) {
        return ((float)trackDistance/car.getSpeed() * car.getBatteryDrainage()) <= 100;
    }
}
