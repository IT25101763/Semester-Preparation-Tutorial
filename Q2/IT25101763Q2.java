public class IT25101763Q2 {
    public static void main(String[] args) {

        //initialization
        int[] A = {10, 20, 30, 40,50};
        int[] B = {34, 67, 12, 89, 12};
        int[] C = new int[5];

        //adding
        for (int i = 0; i < C.length; i++){
            C[i] = A[i] + B[i];
        }

        //printing
        System.out.print("Array C: [");
        for (int i = 0; i < C.length; i++){
            System.out.print(C[i]);
            if (i>=4){
                break;
            }
            System.out.print(", ");
        }
        System.out.println("]");

    }
}
