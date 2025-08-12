public class TestMyMethod {
    public static void main(String[] args){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        MyLinkedList<Integer> list1 = new MyLinkedList<>();

        System.out.println("First testChecking if the method work on an empty list");
        System.out.println(list.getMax());

        System.out.println("\nSecond test with values on the list, list1 with less number of values than list2");
        list.append(new Integer(-10));
        list.append(new Integer(2));
        list.append(new Integer(3));


        list1.append(new Integer(-10));
        list1.append(new Integer(4));
        list1.append(new Integer(6));
        list1.append(new Integer(9));
        list1.append(new Integer(5));
        list1.append(new Integer(2));

        System.out.println("This is the max number from the first list: "+list.getMax());
        System.out.println();
        System.out.println("This is the max number from the second list: " +list1.getMax());
        System.out.println();
        System.out.println("This is the min number from the first list: " +list.getMin());
        System.out.println();
        System.out.println("This is the min number from the second list: " +list1.getMin());
        System.out.println();
        System.out.println("This is the list of number found to be equal from both list: " +list.equals(list1));

        list.clear();
        list1.clear();

        System.out.println("\nThird test with values on the list, list2 with less number of values than list1");
        list.append(new Integer(10));
        list.append(new Integer(2));
        list.append(new Integer(3));
        list.append(new Integer(9));
        list.append(new Integer(5));
        list.append(new Integer(2));

        list1.append(new Integer(10));
        list1.append(new Integer(4));
        list1.append(new Integer(6));
        list1.append(new Integer(9));

        System.out.println("This is the max number from the first list: "+list.getMax());
        System.out.println();
        System.out.println("This is the max number from the second list: " +list1.getMax());
        System.out.println();
        System.out.println("This is the min number from the first list: " +list.getMin());
        System.out.println();
        System.out.println("This is the min number from the second list: " +list1.getMin());
        System.out.println();
        System.out.println("This is the list of number found to be equal from both list: " +list.equals(list1));

        list.clear();
        list1.clear();

        System.out.println("\nForth test with values on the list, list2 with equal number values than list1");
        list.append(new Integer(10));
        list.append(new Integer(2));
        list.append(new Integer(3));
        list.append(new Integer(9));
        list.append(new Integer(5));
        list.append(new Integer(2));

        list1.append(new Integer(10));
        list1.append(new Integer(2));
        list1.append(new Integer(3));
        list1.append(new Integer(9));
        list1.append(new Integer(5));
        list1.append(new Integer(2));

        System.out.println("This is the max number from the first list: "+list.getMax());
        System.out.println();
        System.out.println("This is the max number from the second list: " +list1.getMax());
        System.out.println();
        System.out.println("This is the min number from the first list: " +list.getMin());
        System.out.println();
        System.out.println("This is the min number from the second list: " +list1.getMin());
        System.out.println();
        System.out.println("This is the list of number found to be equal from both list: " +list.equals(list1));

        list.clear();
        list1.clear();

        System.out.println("\nFifth test with values on the list,  with just one object");
        list.append(new Integer(10));
        list.append(new Integer(2));
        list.append(new Integer(3));
        list.append(new Integer(9));
        list.append(new Integer(5));
        list.append(new Integer(2));

        Integer Numb = new Integer(9);


        System.out.println("This is the max number from the first list: "+list.getMax());
        System.out.println();
        System.out.println("This is the max number from the second list: " +list1.getMax());
        System.out.println();
        System.out.println("This is the min number from the first list: " +list.getMin());
        System.out.println();
        System.out.println("This is the list of number found to be equal from both list: " +list.equals(Numb));


    }
}
