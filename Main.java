import java.io.BufferedReader;
import java.io.FileReader;

class Main
{
    private static Calendar loadData(String fileName) {
        Calendar calendar = new Calendar();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line = br.readLine(); // skip header

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                String id = parts[0].trim();
                String title = parts[1].trim();

                // date yyyy-mm-dd
                String[] d = parts[2].trim().split("-");
                Date date = new Date(
                    Integer.parseInt(d[0]),
                    Integer.parseInt(d[1]),
                    Integer.parseInt(d[2])
                );

                // time in AM/PM format
                Time start = parseAMPM(parts[3].trim());

                // length in minutes
                int minutes = Integer.parseInt(parts[4].trim());
                Time length = Time.secondsToTime(minutes * 60);

                Meeting m = new Meeting(id, title, date, start, length);
                calendar.add(m);
            }

        } catch (Exception e) {
            System.out.println("Error reading file: " + e);
        }

        return calendar;
    }

    // Convert "2:07 PM" to Time(14, 07, 00)
    private static Time parseAMPM(String s) {
        String[] parts = s.split(" ");
        String[] hm = parts[0].split(":");

        int hour = Integer.parseInt(hm[0]);
        int minute = Integer.parseInt(hm[1]);
        int second = 0;

        boolean isPM = parts[1].equalsIgnoreCase("PM");

        if (isPM && hour != 12) hour += 12;
        if (!isPM && hour == 12) hour = 0;

        return new Time(hour, minute, second);
    }

    public static void main(String[] args) {
        Calendar calendar = loadData("meetings.csv");

        System.out.println("Calendar:");
        for (Meeting m : calendar) {
            System.out.println("\t" + m);
        }

        System.out.println("number of meetings in conflict: " + calendar.countConflict());
		System.out.println("number of meetings in conflict in January 2025: " +
            calendar.meetingsOnMonth(2025, 1).countConflict());
        System.out.println("number of meetings in conflict on February 1st, 2025: " +
            calendar.meetingsOnDay(new Date(2025, 2, 1)).countConflict());
    }
}
