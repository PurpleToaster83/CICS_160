import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Main {
  public static void main(String[] args) {        
      //library to pull files from
      ArrayList<Media> library = new ArrayList<>();
      library.add(new Video("Nature Documentary", 450.5, "4K", 5000));
      library.add(new Audio("Lo-Fi Study Beats", 5.2, "44.1kHz"));
      library.add(new Video("Lecture Recording", 120.0, "1080p", 1024));
      library.add(new Audio("Podcast Episode 1", 45.0, "48kHz"));

      // ACTIVITY 1: THE PLAYBACK QUEUE (FIFO) TESTS
      System.out.println("---Testing Playlist Queue---");
      /*TODO Instantiate a Queue
        TODO Add at least 3 items from the library to the queue
        TODO Write a loop that plays each item and removes it from the queue*/
      MediaQueue playbackQueue = new MediaQueue();

      Video v1 = new Video("Clip 1", 80.0, "1080p", 2000);
      Video v2 = new Video("Clip 2", 150.0, "4K", 6000);
      Video v3 = new Video("Clip 3", 95.5, "720p", 1500);
      Audio a1 = new Audio("Track 1", 4.5, "44.1kHz");
      Audio a2 = new Audio("Track 2", 6.1, "48kHz");

      playbackQueue.addToQueue(v1);
      playbackQueue.addToQueue(v2);
      playbackQueue.addToQueue(v3);
      playbackQueue.addToQueue(a1);
      playbackQueue.addToQueue(a2);

      while (!playbackQueue.isEmpty()) {
          playbackQueue.playNext();
      }

      playbackQueue.playNext();
      
      
      System.out.println("\n");

      // ACTIVITY 2: THE UNDO COMMAND (LIFO) TESTS
      System.out.println("---Testing Undo Stack---");

      /*TODO Instantiate a Stack of Media objects here
        TODO add 3 NEW files to the library. 
              Every time you add a file to the 'library' ArrayList, push it onto your stack!
        TODO Test the logic to "Undo" the last addition */
        ActionHistory test = new ActionHistory();
        test.recordAdd(v1);
        test.recordAdd(v2);
        test.recordAdd(v3);
        test.recordAdd(a1);
        test.recordAdd(a2);

        System.out.println(test.undoLastAdd(library));
        System.out.println(test.undoLastAdd(library));

      System.out.println("\n");

      // ACTIVITY 3: THE CIRCULAR BUFFER TESTS
      System.out.println("--- Testing Circular Buffer ---");
      /*TODO Create a standard array of Strings of size 5
        TODO add 7 strings to the array, make*/

  }
}