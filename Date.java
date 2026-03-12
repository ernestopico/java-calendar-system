class Date implements Comparable<Date>
{
    private final int year;
    private final int month;
    private final int day;

    public Date(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }

    public String toString() {
        return year + "-" + (month < 10 ? "0" : "") + month + "-" + (day < 10 ? "0" : "") + day;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Date) {
            Date d = (Date) obj;
            return d.year == this.year && d.month == this.month && d.day == this.day;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return year * 10000 + month * 100 + day;
    }

    @Override
    public int compareTo(Date d) {
        return this.hashCode() - d.hashCode();
    }
}
