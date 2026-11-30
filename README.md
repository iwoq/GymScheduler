# GymScheduler
This project aims to review your events for the day and your preferences and recommend the best times for you to go to the gym.
## The Problem
Trying to find a good time to go the gym has been difficult. As a college student the schedule can be very full.
## How it works
This program accepts preferences from a user and their events. They will then be given the best possible time to workout. 
![Architecture Diagram](./src/main/java/gymScheduler/flowchart.png)
***See Flow Chart***
## Tech Stack
- Language: Java
- Libraries: 
  1. Java Time API
  2. Java ArrayList
 ## Future Plans
- [ ] User Interface
- [x] Find Workouts for a whole week
- [ ] Track Workouts
- [ ] Retrieve Events from Google Calendar
## Setup Instructions
  1. Clone the Repository, git clone https://github.com/iwoq/GymScheduler.git
  2. Open the repository in an IDE
  3. Cd into the gymScheduler folder
  4. Compile the files, javac *.java
  5. run UserPrompts, java UserPrompts
  6. Follow the prompts in the terminal
  7. Note: Java 25 or later is required
## How to use the program
  1. Enter workout time in minutes
  2. Enter preferred workout time
  3. Enter your events
  4. Enter the date you want to schedule the gym for
  5. Review recommended times
  6. Note: All times and dates must follow yyyy-MM-dd HH:mm (24 hour time) or yyyy-MM-dd
## Sample run of the program
Welcome to the Gym Scheduler!
Please enter your preferences:

- How long do you want your workouts to be? (In minutes):
- 60
- What time of day do you prefer to work out? (Morning, Afternoon, Evening, Night):
- afternoon
- Please enter your events for the week. (Enter done when finished):

- Enter the name of the event:
- Class
- Enter the start time of the event (yyyy-MM-dd HH:mm):
- 2026-11-30 09:00
- Enter the end time of the event (yyyy-MM-dd HH:mm):
- 2026-11-30 11:00
- Enter the name of the event:
- Work
- Enter the start time of the event (yyyy-MM-dd HH:mm):
- 2026-11-30 14:00
- Enter the end time of the event (yyyy-MM-dd HH:mm):
- 2026-11-30 16:00
- Enter the name of the event:
- Class
- Enter the start time of the event (yyyy-MM-dd HH:mm):
- 2026-12-01 10:00
- Enter the end time of the event (yyyy-MM-dd HH:mm):
- 2026-12-01 12:00
- Enter the name of the event:
- Meeting
- Enter the start time of the event (yyyy-MM-dd HH:mm):
- 2026-12-02 13:00
- Enter the end time of the event (yyyy-MM-dd HH:mm):
- 2026-12-02 15:00
- Enter the name of the event:
- Class
- Enter the start time of the event (yyyy-MM-dd HH:mm):
- 2026-12-03 08:00
- Enter the end time of the event (yyyy-MM-dd HH:mm):
- 2026-12-03 12:00
- Enter the name of the event:
- Work
- Enter the start time of the event (yyyy-MM-dd HH:mm):
- 2026-12-04 09:00
- Enter the end time of the event (yyyy-MM-dd HH:mm):
- 2026-12-04 13:00
- Enter the name of the event:
- done
- Enter the date of the start of the week you want to see avaliable time slots for. (yyyy-MM-dd):
- 2026-11-30
- Here are your recommended time slots for Monday:
- Start: 2026-11-30 12:00 End: 2026-11-30 13:00
- Start: 2026-11-30 13:00 End: 2026-11-30 14:00
- Start: 2026-11-30 16:00 End: 2026-11-30 17:00
- Here are your recommended time slots for Tuesday:
- Start: 2026-12-01 12:00 End: 2026-12-01 13:00
- Start: 2026-12-01 13:00 End: 2026-12-01 14:00
- Start: 2026-12-01 14:00 End: 2026-12-01 15:00
- Start: 2026-12-01 15:00 End: 2026-12-01 16:00
- Start: 2026-12-01 16:00 End: 2026-12-01 17:00
- Here are your recommended time slots for Wednesday:
- Start: 2026-12-02 12:00 End: 2026-12-02 13:00
- Start: 2026-12-02 15:00 End: 2026-12-02 16:00
- Start: 2026-12-02 16:00 End: 2026-12-02 17:00
- Here are your recommended time slots for Thursday:
- Start: 2026-12-03 12:00 End: 2026-12-03 13:00
- Start: 2026-12-03 13:00 End: 2026-12-03 14:00
- Start: 2026-12-03 14:00 End: 2026-12-03 15:00
- Start: 2026-12-03 15:00 End: 2026-12-03 16:00
- Start: 2026-12-03 16:00 End: 2026-12-03 17:00
- Here are your recommended time slots for Friday:
- Start: 2026-12-04 13:00 End: 2026-12-04 14:00
- Start: 2026-12-04 14:00 End: 2026-12-04 15:00
- Start: 2026-12-04 15:00 End: 2026-12-04 16:00
- Start: 2026-12-04 16:00 End: 2026-12-04 17:00
- Here are your recommended time slots for Saturday:
- Start: 2026-12-05 12:00 End: 2026-12-05 13:00
- Start: 2026-12-05 13:00 End: 2026-12-05 14:00
- Start: 2026-12-05 14:00 End: 2026-12-05 15:00
- Start: 2026-12-05 15:00 End: 2026-12-05 16:00
- Start: 2026-12-05 16:00 End: 2026-12-05 17:00
- Here are your recommended time slots for Sunday:
- Start: 2026-12-06 12:00 End: 2026-12-06 13:00
- Start: 2026-12-06 13:00 End: 2026-12-06 14:00
- Start: 2026-12-06 14:00 End: 2026-12-06 15:00
- Start: 2026-12-06 15:00 End: 2026-12-06 16:00
- Start: 2026-12-06 16:00 End: 2026-12-06 17:00
## Demo
https://www.youtube.com/watch?v=NVfS3zg-YtU
## Author
Robert Bowling, https://github.com/iwoq
