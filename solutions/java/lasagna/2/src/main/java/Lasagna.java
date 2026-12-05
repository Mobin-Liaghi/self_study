public class Lasagna {
    public int expectedMinutesInOven() {
        return 40;
    }

    public int remainingMinutesInOven(int hasBeenInOvenFor) {
        return new Lasagna().expectedMinutesInOven() - hasBeenInOvenFor;
    }

    public int preparationTimeInMinutes(int numberOfLayers) {
        return numberOfLayers * 2;
    }

    public int totalTimeInMinutes(int numberOfLayers, int hasBeenInOvenFor) {
        return new Lasagna().preparationTimeInMinutes(numberOfLayers) + hasBeenInOvenFor;
    }
}
