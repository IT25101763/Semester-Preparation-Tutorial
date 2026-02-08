public class IT25101763Q1 {
    public static void main(String[] args) {

        int miles = 26;
        int yards = 385;
        double km;

        double milestokm = miles*1.609;
        double ytokm = (yards/1760.0) * 1.609;

        km = milestokm + ytokm;

        System.out.println("Distance in Km: " + km);
    }
}



















