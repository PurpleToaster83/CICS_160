public class Event implements Comparable<Event> {
    private String date;
    private String description;
    private Event next;
    private Event previous;
    
    public Event(String date) {
        this.date = date;
        this.description = "NA";
    }

    public Event(String date, String description) {
        this.date = date;
        this.description = description;
    }

    public int compareTo(Event other) {
        return this.date.compareTo(other.getDate());
    }

    public boolean equals(Object o) {
        return o instanceof Event && ((Event) o).date.equals(date);
    }

    public String toString() {
        return "[" + date + "]";
    }

    public String getDate() {
        return this.date;
    }

    public String getDescription() {
        return this.description;
    }

    public Event getNext() {
        return this.next;
    }

    public Event getPrevious() {
        return this.previous;
    }

    public void setDescription(String newDescription) {
        this.description = newDescription;
    }

    public void setNext(Event newNext) {
        this.next = newNext;
    }

    public void setPrevious(Event newPrevious) {
        this.previous = newPrevious;
    }
}
