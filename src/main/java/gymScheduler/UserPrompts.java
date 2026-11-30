import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.LocalDate;

public class UserPrompts {
    public static void main(String[] args) {
        System.out.println("Welcome to the Gym Scheduler!");
        ArrayList<CalendarEvent> events = new ArrayList<>();
        IO.println("Please enter your preferences:\n");
        String workoutDuration = "";
        String preferredWorkoutTime = "";
        int workoutDurationInt = 0;
        // Foramtter for the dateTime parsing
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        while (true) {
            // try to catch if user enters a non-integer
            try {
                workoutDuration = IO.readln("How long do you want your workouts to be? (In minutes):\n");
                workoutDurationInt = Integer.parseInt(workoutDuration);
                if (workoutDurationInt <= 0) {
                    System.out.println("Please enter a positive number.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
        while (true) {
            preferredWorkoutTime = IO
                    .readln("What time of day do you prefer to work out? (Morning, Afternoon, Evening, Night):\n")
                    .toLowerCase();
            if (preferredWorkoutTime.toLowerCase().equals("morning")
                    || preferredWorkoutTime.toLowerCase().equals("afternoon")
                    || preferredWorkoutTime.toLowerCase().equals("evening")
                    || preferredWorkoutTime.toLowerCase().equals("night")) {
                break;
            } else {
                System.out.println("Please enter a valid time of day.");
            }
        }
        UserPreferences userPreferences = new UserPreferences(workoutDurationInt, preferredWorkoutTime);
        IO.println("Please enter your events for the week. (Enter done when finished):\n");
        while (true) {
            String eventName = IO.readln("Enter the name of the event:\n");
            String start;
            String end;
            LocalDateTime startTime;
            LocalDateTime endTime;

            if (eventName.equals("done")) {
                break;
            }
            // try to catch if user enters an invalid date or time
            try {
                start = IO.readln("Enter the start time of the event (yyyy-MM-dd HH:mm):\n");
                startTime = LocalDateTime.parse(start, formatter);

            } catch (DateTimeParseException e) {
                System.out.println("Please enter a valid date and time.");
                continue;
            }
            // try to catch if user enters an invalid date or time
            try {
                end = IO.readln("Enter the end time of the event (yyyy-MM-dd HH:mm):\n");
                endTime = LocalDateTime.parse(end, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Please enter a valid date and time.");
                continue;
            }
            // check for times are the same or end time is before start time
            if (endTime.isBefore(startTime)) {
                System.out.println("End time cannot be before start time.");
                continue;
            }
            if (endTime.isEqual(startTime)) {
                System.out.println("End time cannot be the same as start time.");
                continue;
            }
            CalendarEvent event = new CalendarEvent(eventName, startTime, endTime);
            events.add(event);

        }
        LocalDate date;
        while (true) {
            // try to catch invalid dates
            try {
                date = LocalDate.parse(
                        IO.readln(
                                "Enter the date of the start of the week you want to see avaliable time slots for. (yyyy-MM-dd):\n"),
                        DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Please enter a valid date.");
                continue;
            }

        }
        String day;
        //loop through 7 days 
        for (int i = 0; i < 7; i++) {
            //update date for the next day
            LocalDate dateCheck = date.plusDays(i);
            day = dateCheck.getDayOfWeek().toString();
            //convert to 1 uppercase in string
            day = day.substring(0, 1).toUpperCase() + day.substring(1).toLowerCase();
            // get recomendations for current day
            ArrayList<TimeSlot> recommendedSlots = GymScheduler.findAllSlotsAndRecommend(events, day,
                    dateCheck.atStartOfDay(),
                    userPreferences);
            IO.println("Here are your recommended time slots for " + day + ":");
            //check for no recomendations
            if (recommendedSlots.size() == 0) {
                IO.println("No avaliable slots on this day");
            } else {
                for (int j = 0; j < recommendedSlots.size(); j++) {
                    TimeSlot slot = recommendedSlots.get(j);
                    IO.println(
                            "Start: " + slot.getStartTime().format(formatter) + " End: "
                                    + slot.getEndTime().format(formatter));

                }

            }

        }

    }
}