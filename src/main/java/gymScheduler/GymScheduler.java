import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.Duration;

public class GymScheduler {
    public static void main(String[] args) {
    }

    // simple bubble sort to sort events by time
    public static void sort(ArrayList<CalendarEvent> events) {
        for (int i = 0; i < events.size() - 1; i++) {
            for (int j = 0; j < events.size() - 1 - i; j++) {
                if (events.get(j).getStartTime()
                        .isAfter(events.get(j + 1).getStartTime())) {
                    CalendarEvent tempEvent = events.get(j);
                    events.set(j, events.get(j + 1));
                    events.set(j + 1, tempEvent);
                }
            }
        }
    }

    // orgionally had the method as just finding all slots, but after writing
    // recomendSlots,
    // I decided to combine the return after recomendations into this method
    public static ArrayList<TimeSlot> findAllSlotsAndRecommend(
            ArrayList<CalendarEvent> events,
            String day,
            LocalDateTime date,
            UserPreferences preferences) {
        int duration = preferences.getWorkoutDuration();
        ArrayList<TimeSlot> available = new ArrayList<>();
        // set start to midnight day 1 and end midnight the next day
        LocalDateTime start = date.toLocalDate().atStartOfDay();
        LocalDateTime end = start.plusDays(1);
        // sort events
        sort(events);
        LocalDateTime currentTime = start;
        // Check each event
        for (int i = 0; i < events.size(); i++) {
            CalendarEvent event = events.get(i);
            // skip events outisde the day the user selected
            if (!event.getEndTime().isAfter(start)
                    || !event.getStartTime().isBefore(end)) {
                continue;
            }
            LocalDateTime eventStart;
            LocalDateTime eventEnd;
            // failsafe to adjust event start if it starts before the day
            if (event.getStartTime().isBefore(start)) {
                eventStart = start;
            } else {
                eventStart = event.getStartTime();
            }
            // failsafe to adjust event end if it ends after the day
            if (event.getEndTime().isAfter(end)) {
                eventEnd = end;
            } else {
                eventEnd = event.getEndTime();
            }
            // Check free time before the event
            if (eventStart.isAfter(currentTime)) {
                long freeMinutes = Duration.between(
                        currentTime, eventStart).toMinutes();
                // switched from displaying a large chunk to displaying many chunks in that
                // big chunk that are divided by the duration
                if (freeMinutes >= duration) {
                    LocalDateTime slotStart = currentTime;
                    while (Duration.between(slotStart, eventStart).toMinutes() >= duration) {
                        LocalDateTime slotEnd = slotStart.plusMinutes(duration);
                        available.add(new TimeSlot(slotStart, slotEnd, day));
                        slotStart = slotEnd;
                    }
                }
            }
            // Update current time
            if (eventEnd.isAfter(currentTime)) {
                currentTime = eventEnd;
            }
        }
        // Check free time after the last event
        long freeMinutes = Duration.between(currentTime, end).toMinutes();
        if (freeMinutes >= duration) {
            LocalDateTime slotStart = currentTime;
            // switched from displaying a large chunk to displaying many chunks in that
            // big chunk that are divided by the duration
            while (Duration.between(slotStart, end).toMinutes() >= duration) {
                LocalDateTime slotEnd = slotStart.plusMinutes(duration);
                available.add(new TimeSlot(slotStart, slotEnd, day));
                slotStart = slotEnd;
            }
        }
        // return the recomended slots using the avaliable slots
        return recommendSlots(available, preferences);
    }

    public static ArrayList<TimeSlot> recommendSlots(ArrayList<TimeSlot> avaliable, UserPreferences userPreferences) {
        ArrayList<TimeSlot> recommend = new ArrayList<>();
        // loop through all avaliable times
        for (int i = 0; i < avaliable.size(); i++) {
            TimeSlot slot = avaliable.get(i);
            // get hour of the start time
            int hour = slot.getStartTime().getHour();
            // check if the starting hour matches user preferences
            if (userPreferences.getPreferredWorkoutTime().equals("morning") && hour >= 6 && hour < 12) {
                recommend.add(slot);
            } else if (userPreferences.getPreferredWorkoutTime().equals("afternoon") && hour >= 12 && hour < 17) {
                recommend.add(slot);
            } else if (userPreferences.getPreferredWorkoutTime().equals("evening") && hour >= 17 && hour < 22) {
                recommend.add(slot);
            } else if (userPreferences.getPreferredWorkoutTime().equals("night") && (hour >= 22 || hour < 6)) {
                recommend.add(slot);
            }
        }
        return recommend;
    }

}