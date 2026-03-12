class Time implements Comparable<Time>
{
    private final int hour;
    private final int minute;
    private final int second;

    public static final Time t0 = new Time(0, 0, 0);
    public static final Time t24 = new Time(24, 0, 0);

    public Time(int hour, int minute, int second) {
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    @Override
    public String toString() {
        return (hour < 10 ? "0" : "") + hour + ":" + (minute < 10 ? "0" : "") + minute + ":" + (second < 10 ? "0" : "") + second;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Time) {
            Time t = (Time) obj;
            return t.hour == this.hour && t.minute == this.minute && t.second == this.second;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return hour * 3600 + minute * 60 + second;
    }

    @Override
    public int compareTo(Time t) {
        return this.hashCode() - t.hashCode();
    }

    public static Time secondsToTime(int s) {
        int hou = s / 3600;
        int min = s % 3600 / 60;
        int sec = s % 3600 % 60;
        return new Time(hou, min, sec);
    }

    public Time add(Time t) {
        int sum = (this.hashCode() + t.hashCode()) % t24.hashCode();
        return secondsToTime(sum);
    }
}
