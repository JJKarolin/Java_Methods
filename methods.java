import java.util.Scanner;
class methods{ 
    static Scanner sc = new Scanner(System.in);
    static int name,T,E,M,S,SS,total; 
    public static void  main(String[] args)
    {   
        Hellow();
        System.out.println(messg());  
    }
    //without argument without return type
    static void Hellow()
    {  
        System.out.println("Enter You Name : ");
        name = sc.nextLine();
        System.out.println("Enter Tamil Marks :");
        T = sc.nextInt();
        System.out.println("Enter English Marks :");
        E = sc.nextInt();
        System.out.println("Enter Math Marks :");
        M = sc.nextInt();
        System.out.println("Enter Science Marks :");
        S = sc.nextInt();
        System.out.println("Enter Social Marks :");
        SS = sc.nextInt(); 
        System.out.println(name + " - Total : " +  marks(T,E,M,S,SS) + " " + (marks(T,E,M,S,SS) > 400 ? "GRADE A" : "GRADE B" ));
        tamil(T);
    }
    // without argument with return type
    static String messg()
    {
        String Fname = "Welcome to Java Course";
        return Fname;
    }
    // with argument with return type
    static int marks(int TT,int EE,int MM,int SC, int SSI)
    {
       total = TT + EE + MM + SC + SSI;
       return total;
    }
    // with argument without retun type
    static void tamil(int tamil)
    {
        System.out.println("Your Tamil Marks : " + tamil); 
    }
}