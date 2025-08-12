
public class QueueAsMyLinkedList<E> {
    private int size;
    MyLinkedList<E> theQueue;
    public QueueAsMyLinkedList()
    {
        theQueue = new MyLinkedList<>();
    }
    public void enqueue(E newElement)
    {
        theQueue.append(newElement);
        size++;
    }
    public E dequeue()
    {
        E temp = null;
        boolean isDone = false;
        temp = theQueue.getFirst();
        if (temp != null)
        {
            isDone = theQueue.delete(temp);
        }
        if (isDone)
        {
            return temp;
        }else{
            return null;
        }
    }

    //size of queue
    public int getSize(){
        return size;
    }
    //is empty queue
    public boolean isEmptyQue(){
        if(theQueue.getLast() == null)
            return true;
        return false;
    }
    @Override
    public String toString()
    {
        return theQueue.toString();
    }
}