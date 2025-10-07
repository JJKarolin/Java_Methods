class methover{
    static String name;
    static int age;
    static double amount;
    static boolean pay = false;
    public static void  main(String[] args)
    {
       System.out.println("Your name : " + Fname());
       System.out.println("Your Age : " + Age());
       System.out.println("Your Balance Amount : " + Amount());
       System.out.println(paid() == true ? "You ara Paid" : "You are nor paid");
    }
    static String Fname()
    { 
        name = "Dhivya";
        return  name; 
    }
    static int Age()
    {
        age = 27;
        return age;
    }
    static double Amount()
    {
       amount = 120.24;
       return amount;
    }
    static boolean paid()
    {
        pay = true;
        return  pay;
    }
}