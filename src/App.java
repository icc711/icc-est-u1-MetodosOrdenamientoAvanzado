public class App {
    public static void main(String[] args) throws Exception {
        int [] numbers = {8, 3, 5, 1, 9, 6};
        Merge MergeSort = new Merge();

        System.out.println("Arreglo original: ");
        printArray(numbers);

        MergeSort.MergeSort(numbers);
        System.out.println("Arreglo ordenado: ");
        printArray(numbers);
    }
    public static void printArray(int[] args) {
        for (int value : args){
            System.out.print(value + ", ");
        }
        System.out.println();
        
    }
}
