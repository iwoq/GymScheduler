public class UserPreferences {
    private int workoutDuration;
    private String preferredWorkoutTime;

    public UserPreferences(int workoutDuration, String preferredWorkoutTime) {
        this.workoutDuration = workoutDuration;
        this.preferredWorkoutTime = preferredWorkoutTime;
    }

    public int getWorkoutDuration() {
        return this.workoutDuration;
    }

    public String getPreferredWorkoutTime() {
        return this.preferredWorkoutTime;
    }

}
