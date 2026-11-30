public class Timeline {
    Event start;
    Event end;
    int count;

    public Timeline() {
        this.start = null;
        this.end = null;
        this.count = 0;
    }

    public int size() {
        return count;
    }

    public Event getStart() {
        return this.start;
    }

    public Event getEnd() {
        return this.end;
    }

    public void setStart(Event newStart) {
        this.start = newStart;
    }

    public void setEnd(Event newEnd) {
        this.end = newEnd;
    }

    public String toString() {
        return "";
    }
}
