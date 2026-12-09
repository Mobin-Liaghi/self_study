public class CarsAssemble {
    
    private final int CARS_PER_HOUR = 221;
    
    private double productionRate (int speed) {
        return CARS_PER_HOUR * speed;
    }

    public double productionRatePerHour(int speed) {
        if (1 <= speed & speed <= 4) {
            return productionRate(speed);
        }
        else if (5 <= speed & speed <= 8) {
            return productionRate(speed) * 0.9; 
        } 
        else if (speed == 9) {
            return productionRate(speed) * 0.8;
        }
        return productionRate(speed) * 0.77;
    }

    public int workingItemsPerMinute(int speed) {
        return (int) productionRatePerHour(speed) / 60;
    }
}
