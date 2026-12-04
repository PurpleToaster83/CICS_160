import java.util.LinkedList;;

public class quiz_practice {
    public static void main(String[] args) {

    }

    public void filterUnderAverage(LinkedList<Integer> lis) {
        int avg = 0;
        for(int e : lis) {
            avg += e;
        }
        avg /= lis.size();

        for(int e : lis) {
            if(e < avg) {
                lis.remove(e);
            }
        }
    }
}
