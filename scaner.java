import java.util.Scanner;
class scaner{
    public static void main(String[] args)
    {
         Scanner sc = new Scanner(System.in);

         System.out.println("Enter a Number :");
         int num = sc.nextInt();
         System.out.println(num %  2 == 0 ? "Even Number" : "ODD Number");

         System.out.println("Enter Your Name :");
         String name = sc.nextLine();
         System.out.println("Hi :" + name);

         System.out.println("Enter two Numbers :");
         int one  = sc.nextInt();
         int two  = sc.nextInt();
         System.out.println(one > two ? "Largest Numer : " + one : "Largest Number" + two);

        System.out.println("Enter Your Name :");
        String name = sc.nextLine(); 
        System.out.println("Enter your  Age :");
        int age = sc.nextInt();
        System.out.println("Name : " + name + "Age : " + age);
    }
}