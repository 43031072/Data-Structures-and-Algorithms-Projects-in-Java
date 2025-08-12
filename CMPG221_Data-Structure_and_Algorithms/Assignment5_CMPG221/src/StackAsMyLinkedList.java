public class StackAsMyLinkedList<E> {
    MyLinkedList<E> theStack;
    private int size;
    public StackAsMyLinkedList()
    {
        theStack = new MyLinkedList<E>();
    }
    public void push(E newElement)
    {
        theStack.prepend(newElement);
        size++;
    }
    public E pop()
    {
        E temp = null;
        boolean isDone = false;
        temp = theStack.getFirst();
        if (temp != null)
        {
            isDone = theStack.delete(temp);
            size--;
        }
        if (isDone)
        {
            return temp;
        }else{
            return null;
        }
    }

    //size
    public int getSize(){
        return size;
    }

    //is empty
    public boolean isEmpty(){
        if(theStack.getFirst() == null)
            return true;
        return false;
    }

    @Override
    public String toString()
    {
        return theStack.toString();
    }
}