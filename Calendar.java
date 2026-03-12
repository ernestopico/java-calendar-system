import java.util.TreeSet;
import java.util.SortedSet;

class Calendar extends TreeSet<Meeting>
{
    public Calendar() {
        super();
    }

    public Calendar(SortedSet<Meeting> set) {
        super(set);
    }

    public int countConflict() {
		int conflicts = 0;
		Meeting prev = null;
		boolean previousCounted = false;

		for (Meeting curr : this) {
			if (prev != null && prev.intersect(curr)) {
				if (!previousCounted) {
					conflicts++;        
					previousCounted = true;
				}
				conflicts++;            
			} 
			else{
            previousCounted = false; 
        }
        prev = curr;
    }
    return conflicts;
}


    public Calendar meetingsOnDay(Date date) {
        Meeting start = new Meeting("LOW", "", date, Time.t0, Time.t0);
        Meeting end   = new Meeting("HIGH", "", date, Time.t24, Time.t0);

        SortedSet<Meeting> subset = this.subSet(start, end);
        return new Calendar(subset);
    }

    public Calendar meetingsOnMonth(int year, int month) {
        Date first = new Date(year, month, 1);

        Date nextMonth;
        if (month == 12) {
            nextMonth = new Date(year + 1, 1, 1);
        } else {
            nextMonth = new Date(year, month + 1, 1);
        }

        Meeting start = new Meeting("LOW", "", first, Time.t0, Time.t0);
        Meeting end   = new Meeting("HIGH", "", nextMonth, Time.t0, Time.t0);

        SortedSet<Meeting> subset = this.subSet(start, end);
        return new Calendar(subset);
    }
}