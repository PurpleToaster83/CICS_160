public class Event implements Comparable<Event> {
    private String date;
    private String description;
    private Event next;
    private Event previous;

    public Event(String date) {
        this.date = date;
        this.description = "N/A";
        this.next = null;
        this.previous = null;
    }

    public Event(String date, String description) {
        this.date = date;
        this.description = description;
        this.next = null;
        this.previous = null;
    }

    public int compareTo(Event other) {
        if(Integer.parseInt(other.getDate().substring(0, 4)) < Integer.parseInt(this.date.substring(0, 4))) {
            return -1;
        }
        else if(Integer.parseInt(other.getDate().substring(0, 4)) > Integer.parseInt(this.date.substring(0, 4))) {
            return 1;
        }
        else if(Integer.parseInt(other.getDate().substring(5, 7)) < Integer.parseInt(this.date.substring(5, 7))) {
            return -1;
        }
        else if(Integer.parseInt(other.getDate().substring(5, 7)) > Integer.parseInt(this.date.substring(5, 7))) {
            return 1;
        }
        else if(Integer.parseInt(other.getDate().substring(8)) < Integer.parseInt(this.date.substring(8))) {
            return -1;
        }
        else if(Integer.parseInt(other.getDate().substring(8)) > Integer.parseInt(this.date.substring(8))) {
            return 1;
        }
        return 0;
    }

    public boolean equals(Object o) {
        return (o instanceof Event && this instanceof Event && ((Event)o).getDate().equals(this.date)) ? true : false;
    }

    public String toString() {
        // need to be smarter about to string for if 2 for the month number
        return "[" + date.substring(0, 4) + "-" + date.substring(5, 7) + "-" + date.substring(8) + "]";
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
