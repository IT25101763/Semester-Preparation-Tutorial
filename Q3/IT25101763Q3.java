class EvenOddNumber {

    static boolean findEvenOrOdd(int i){
        return i % 2 == 0;
    }

}

public class IT25101763Q3 {
    public static void main(String[] args) {

        EvenOddNumber checker = new EvenOddNumber();

        int[] numbers = {10, 25, 37, 44, 67};

        for (int i = 0; i < numbers.length; i++) {
            if (checker.findEvenOrOdd(numbers[i])) {
                System.out.println(numbers[i] + " is Even");
            } else{
                System.out.println(numbers[i] + " is Odd");
            }

        }

    }
}