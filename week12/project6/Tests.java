public class Tests {
    public static void main(String[] args) {
        Event start = new Event("2026-12-2");
        Event end = new Event("2026-12-1");
        start.setPrevious(null);
        start.setNext(end);
        end.setPrevious(start);
        end.setNext(null);

        Timeline timeline = new Timeline();
        timeline.setStart(start);
        timeline.setEnd(end);


        for(int i = 0; i <= 5; i++) {
            Event add = new Event("2026-" + (int)(Math.random() * 13) + "-" + (int)(Math.random() * 31));
            timeline.add(add);
        }

        System.out.println(timeline);


    }
}
