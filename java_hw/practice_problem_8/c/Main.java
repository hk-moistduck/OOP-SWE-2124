public class Main {
    public static void main(String[] args) {
        
        double[][] grades = {
            {3.75, 3,50, 3.25, 4.00, 3.50},
            {3.50, 3.75, 3.00, 3.50, 4.00},
            {4.00, 3.75, 3.50, 3.75, 3.25},
            {3.25, 3.00, 3.50, 3.75, 3.50},
            {3.50, 4.00, 3.75, 3.25, 3.75}
        };

        double[] credits = {3, 3, 3, 2, 1.5};

        double totalCredits = 0;

        for(int i = 0; i < 5; i++){
            totalCredits += credits[i];
        }

        for(int i = 0; i < 5; i++){
            double totalPoints = 0;

            for(int j = 0; j < 5; j++){
                totalPoints += grades[i][j] * credits[j];
            }

            double cgpa = totalPoints / totalCredits;

            System.out.println( " Student " + (i + 1) + " CGPA: " + cgpa);
        }
    }
}
