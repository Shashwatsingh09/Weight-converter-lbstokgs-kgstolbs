import java.util.Scanner;

public class Main{
  public static void main(String[] args)
  {
    Scanner sc= new Scanner(System.in);

    double weight;
    double newweight;
    int choice;

    System.out.println("Weight conversion program: ");
    System.out.println("Option 1: convert lbs to kg");
    System.out.println("option 2: kg to lbs");
    System.out.print("choose an option: ");

    choice=sc.nextInt();

    if (choice==1){
      System.out.print("Enter your weight in lbs: ");

      weight=sc.nextDouble();

      newweight=weight * 0.4535;
      System.out.println("Your new converted weighjt in kgs is "+newweight+" kg.");
    } else if (choice==2) {
      System.out.print("Enter you weight in kgs: ");
      weight=sc.nextDouble();
      newweight= weight * 2.2046;
      System.out.println("Your new converted weight is lbs is "+newweight+ "lbs.");

    }
    sc.close();


  }
}
