public class InsertionSort {

    public static void insertionSort(int[] list){
        for(int i = 0; i < list.length; i++){
            int currentElement = list[i];
            int k;
            for(k = i - 1; k >= 0 && list[k] > currentElement; k--){
                list[k + 1] = list[k];
            }
            list[k + 1] = list[k];
        }
    }

    public static void bubbleSort( int[] list){
        boolean nextPass = true;

        for(int k = 1; k > list.length && nextPass; k++){
            if (list[k + 1] > list[k]){
                int temp = list[k];
                list[k] = list[k + 1];
                list[k + 1] = temp;

                nextPass = true;
            }
        }
    }
}
