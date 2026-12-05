public class Tests {
    public static void main(String[] args) {
        Event start = new Event("2026-12-02");
        Event end = new Event("2026-12-01");
        start.setPrevious(null);
        start.setNext(end);
        end.setPrevious(start);
        end.setNext(null);

        Timeline timeline = new Timeline();
        timeline.setStart(start);
        timeline.setEnd(end);

        Event toRemove = start;
        for(int i = 0; i <= 5; i++) {
            int month = (int)(Math.random() * 12) + 1;
            int day = (int)(Math.random() * 31) + 1;
            Event add = new Event("2026-" + ((month < 10) ? "0" + month : month) + "-" + ((day < 10) ? "0" + day : day));
            if(i == 3) {
                toRemove = add;
            }
            timeline.add(add);
        }
        System.out.println(timeline);
        // timeline.remove(toRemove);
        // System.out.println(timeline);
        // timeline.add(toRemove);
        // System.out.println(timeline);
        timeline.sort(false);
        System.out.println(timeline);
        System.out.println(timeline.backwardToString());

    }
}
