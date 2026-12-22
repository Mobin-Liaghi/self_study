public class JedliksToyCar {
    private int distance = 0;
    private int percentage = 100;
    
    public static JedliksToyCar buy() {
        JedliksToyCar car = new JedliksToyCar();
        return car;
    }

    public String distanceDisplay() {
        return "Driven " + distance + " meters";
    }

    public String batteryDisplay() {
        if (percentage == 0) {
            return "Battery empty";
        }
        return "Battery at " + percentage + "%";
    }

    public void drive() {
        if (percentage != 0) {
            distance += 20;
            percentage -= 1;
        }
    }
}
