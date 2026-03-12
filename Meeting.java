class Meeting implements Comparable<Meeting>
{
    private String id;
    private String title;
    private Date date;
    private Time startTime;
    private Time endTime;

    public Meeting(String id) {
        this.id = id;
    }

    public Meeting(String id, String title, Date date, Time startTime, Time timeLength) {
        this.id = id;
        this.title = title;
        this.date = date;
        this.startTime = startTime;
        this.endTime = startTime.add(timeLength);
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Meeting) {
            Meeting m = (Meeting) obj;
            return this.id.equals(m.id);
        }
        return false;
    }

    @Override
    public String toString() {
        return title + " on " + date + " from " + startTime + " to " + endTime;
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public int compareTo(Meeting m) {
        if(this.date.equals(m.date)) {
            if(this.startTime.equals(m.startTime)) {
                return this.endTime.compareTo(m.endTime);
            }
            else {
                return this.startTime.compareTo(m.startTime);
            }
        }
        else {
            return this.date.compareTo(m.date);
        }
    }

    public Time timeLength() {
        return Time.secondsToTime(endTime.compareTo(startTime));
    }

    public boolean intersect(Meeting m) {
		return this.date.equals(m.date) && this.endTime.compareTo(m.startTime) > 0 && m.endTime.compareTo(this.startTime) > 0;
	}
		
}
