public class MediaQueue{
    public Media start;
    public Media end;
    public int count;

    public void addToQueue(Media m){ //This is enqueue
        """
        -set var end pointer address to m
        -set m pointer address to null
        """
    }

    public Media playNext(){ //This is dequeue
        """
        -if queue is empty (var count==0), raise java.util.NoSuchElementException
        -set the item var start is pointing at to have a previous address of null
        -set var start to have a next address of null
        -start.play();
        -return the media that was removed (emulates .pop method)
        """
    }
}