
class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
        return new int[] {0, 2, 5, 3, 7, 8, 4};
    }

    public int getToday() {
        return birdsPerDay[birdsPerDay.length - 1];
    }

    public void incrementTodaysCount() {
        ++birdsPerDay[birdsPerDay.length - 1];
    }

    public boolean hasDayWithoutBirds() {
        boolean noBirds = false;
        for (int count : birdsPerDay) {
            if (count == 0) {
                noBirds = true;
                break;
            }
        }
        return noBirds;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int sum = 0;
        if (numberOfDays > birdsPerDay.length) {
            for (int index = 0; index < birdsPerDay.length; index++) {
                sum += birdsPerDay[index];
            }
        }
        else {
            for (int index = 0; index < numberOfDays; index++) {
                sum += birdsPerDay[index];
            }
        }
        return sum;
    }

    public int getBusyDays() {
        int countBusyDays = 0;
        for (int countVisits : birdsPerDay) {
            if (countVisits >= 5) {
                ++countBusyDays;
            }
        }
        return countBusyDays;
    }
}
