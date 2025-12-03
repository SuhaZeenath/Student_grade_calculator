import java.util.*;


public class gradecalculator {
    public static void main(String[] args){
         Scanner sc=new Scanner(System.in);
         /*taking number of subjects as input */
        System.out.println("enter the number of subjects");
        int n_sub=sc.nextInt();

        /*marks as input */
        int[] marks=new int[n_sub];
        System.out.println("enter the marks of each subject");
        for(int i=0;i<n_sub;i++)
        {
            marks[i]=sc.nextInt();
        }
        
        int total=calculateTotal(marks);
        double average=calculateAverage(total,n_sub);
        char grade=calculateGrade(average);
        
        //printing result; total marks, average and grade
        System.out.println("----------RESULT--------");
        System.out.printf("Total marks: %d%n",total);
        System.out.printf("Average: %0.2f%n",average);
        System.out.println("Grade: "+grade); 
        
    }
    //calculating the total marks
        public static int calculateTotal(int[] marks)
        {
                int sum=0;
                for(int m: marks)
                {
                    sum+=m;
                }
                return sum;
        }
        //to calculate the average
        public static double calculateAverage(int total,int n_sub)
        {
            return (double) total/n_sub;
        }
        //to calculate the grade
        public static char calculateGrade(double average)
        {
            if(average>=90)
                return 'A';
            else if(average>=70)
                return 'B';
            else if(average>=55)
                return 'C';
            else if(average>=40)
                return 'D';
            else
                return 'F';
        }

    }

