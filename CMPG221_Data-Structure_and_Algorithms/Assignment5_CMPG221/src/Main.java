//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        StackAsMyLinkedList<Integer> stacklist = new StackAsMyLinkedList<>();

        System.out.println(stacklist.isEmpty());
        System.out.println(stacklist.toString());
        System.out.println();
        stacklist.push(9);
        stacklist.push(23);
        stacklist.push(10);

        System.out.println(stacklist.toString());
        System.out.println(stacklist.getSize());
        System.out.println();
        System.out.println(stacklist.isEmpty());
        stacklist.pop();
        System.out.println(stacklist.toString());
        System.out.println();
        System.out.println(stacklist.isEmpty());
        stacklist.pop();
        System.out.println(stacklist.toString());
        System.out.println(stacklist.getSize());
        System.out.println();
        System.out.println(stacklist.isEmpty());
        stacklist.pop();
        System.out.println(stacklist.toString());
    }
}