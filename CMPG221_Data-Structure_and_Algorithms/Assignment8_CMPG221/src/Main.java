public class Main {
    public static void main(String[] args) {
        MyArrayList<Integer> list = new MyArrayList<>();
        int[] mylist = {23, 33, 53, 63, 93, 13, 11, 20, 61, 15};
        String closeup = "[ ";

        InsertionSort(mylist);

        for(int i = 0; i < mylist.length; i++){
            closeup += mylist[i];
            if(i < mylist.length - 1)
                closeup += ", ";
        }
    }

    public static void InsertionSort(int[] list){
        for(int i = 0; i < list.length; i++){
            int currentElement = list[i];
            System.out.print(currentElement + " ");
            int k;

            for(k = i - 1; k >= 0 && list[k] > currentElement; k--){
                list[k + 1] = list[k];
                System.out.println(list[k]);
            }

            list[k + 1] = currentElement;
        }
    }

}