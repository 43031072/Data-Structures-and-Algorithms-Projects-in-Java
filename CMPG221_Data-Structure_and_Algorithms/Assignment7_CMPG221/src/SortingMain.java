
public class SortingMain {
    public static void main(String[] args) {
        QueueAsMyLinkedList<Integer> pl = new QueueAsMyLinkedList<>();
        pl.enqueue(1);
        pl.enqueue(7);
        pl.enqueue(8);
        pl.enqueue(5);
        pl.enqueue(3);
        //printing out the results starting with unsorted array list then after that is the sorted list of the array list
        System.out.println("Unsorted list " + pl.toString());
        System.out.println("Sorted list " + method(pl, 5)); // Display [1,3,5,7,8]
    }

    public static QueueAsMyLinkedList<Integer> method(QueueAsMyLinkedList pl, int x) {
        int changer  = 0;
        MyArrayListR<Integer> arrayIn = new MyArrayListR<>();
        QueueAsMyLinkedList<Integer> ordered = new QueueAsMyLinkedList<>();

        return Arranging(pl, x, changer, ordered, arrayIn);

    }

    /**Arranging is the helper method to help sort the list using my arraylist class and my linked class
     * This method is greatly created for good cause and it to be taken as my method
     * It uses three classes to work properly*/
    public static QueueAsMyLinkedList Arranging(QueueAsMyLinkedList pl, int x, int Changing, QueueAsMyLinkedList ascendingOrder, MyArrayListR arrayIn) {

        //initiating variables
        Integer s;

        if (x == 0) {
            boolean isSorted = arrayIn.sortList();

            for (int i = 0; i < arrayIn.getSize(); i++) {

                ascendingOrder.enqueue(arrayIn.get(i));
            }
            return ascendingOrder;
        } else {
            s = (Integer) pl.dequeue();
            //add elements to the arraylist
            arrayIn.editing(s);

            return Arranging(pl, x - 1, Changing + 1, ascendingOrder, arrayIn);

        }

    }
}