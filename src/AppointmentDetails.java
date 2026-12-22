public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = check(date);
        this.time = check(time);
        this.room = check(room);
    }

    private String check(String value) {
        return (value == null || value.isBlank()) ? "Not assigned" : value;
    }

    @Override
    public String toString() {
        return "Date: " + date + ", Time: " + time + ", Room: " + room;
    }
}