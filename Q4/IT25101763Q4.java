public class IT25101763Q4 {
    public static void main(String[] args) {

        //5*5 asterisks square
        int i = 0;

        while(i<5){

            int j = 0;

            while(j<5){
                System.out.print("* ");
                j++;
            }

            System.out.print("\n");
            i++;
        }

        //asterisks pyramid
        for (int r = 1; r <= 5; r++) {

            for (int s = r; s < 5; s++) {
                System.out.print(" ");
            }

            for (int c = 1; c <= r; c++) {
                System.out.print("* ");
            }

            System.out.println();
        }

    }
}
