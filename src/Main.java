//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
    public class Main {
    public static void main(String[] args) {
    double[] student1Grades ={2.2, 3.4, 2.1, 4.0, 2.0};
    double[] student2Grades ={3.7, 3.4, 3.1, 3.0, 4.0, 4.0};

    double Gpa1 =Getgpa(student1Grades);
    double Gpa2 = Getgpa(student2Grades);

        System.out.println("Student 1 gpa: " + Gpa1);
        System.out.println("Student 2 gpa: " + Gpa2);

    }
    public static  double Getgpa(double[] grades){
       double sum =0.0;
        for (int i = 0; i < grades.length; i++) {
            sum += grades[i];
        }
        return sum/ grades.length;
    }
}