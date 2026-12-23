package Interview;

public class Conditional {

    //Conditional statment in java
    //if,else,nested if,ladder if,switch cases
    //conditional statement result in boolean

    public static void main(String[] args) {

        //1.if statement if result is true result can show either result false not show

        int time = 12;

        if (time>10);
        {
            System.out.println("good morning");
        }

        System.out.println("===================================");

        String companyname = "infosis";

        if (companyname == ("infosis"));
        {
            System.out.println("same company");}

        System.out.println("================================================");

        //2.if,else statement

        int date = 14;//...Condition

        if (date >= 12)  //...........Statement
        {
            System.out.println("Good afternoon");
        }
        else
        {
            System.out.println("Good Morning");
        }

        System.out.println("==================================");

        //3.Nested if
        long acc = 456789852159L;
        long atmno = 123485217458L;
        short pass = 4568;

        if (acc == 456789852159L)
        {
            if (atmno == 123485217458L)
            {
                if (pass == 4568)
                {
                    System.out.println("acc + atmno + pass");
                    System.out.println("user can do transactions");
                }
                else
                {
                    System.out.println("wrong pass");
                }
            }
            else
            {
                System.out.println("invalid atmno");
            }
        }
        else
        {
            System.out.println("wrong account");
        }

        System.out.println("=================================================");

        //4.Ladder if Examplas  ...//in Ladder if ..if condition is True first that call firstly in sequence result declared

        int mark = 78;       //Single Data use in Laddder

        if (mark>=65)
        {
            System.out.println("Grade A");
        }
        else if (mark>=75)
        {
            System.out.println("Grade B");
        }
        else if (mark >=60)
        {
            System.out.println("Grade C");
        }
        else if (mark>=35)
        {
            System.out.println("Grade D");
        }
        else {
            System.out.println("Fail");
        }

        System.out.println("===============================================");

        //5.Switch cases Exampals
        //..which condition Added in switch cases result also call that cases
        String cases = "Add";     //condition switch case
        int a = 95;
        int b = 7;
        int result;
        double s;
        switch (cases)
        {
            case "Add":
                System.out.println("Addition");
                result = a + b;
                System.out.println(result);
                break;

            case "Minus": System.out.println("Substraction");
                result = a - b;
                System.out.println("result");
                break;

            case "Divide": System.out.println("Dividon");
                result = a / b;
                System.out.println(result);
                break;

            case "Multiply": System.out.println("Multiplication");
                result = a * b;
                System.out.println(result);
                break;

            default: System.out.println("invalid opration");
                System.out.println("This support only Add,Minus,Divide,Multiply");

        }

        System.out.println("================================================");

        //switch cases   //like Arthmatic oprator just add condition

        String product = "Add";
        int d = 55;
        int p = 55;
        int z;
        double i;
        switch (product)
        {
            case "Add":
                System.out.println("Addition");
                z = d + p ;
                System.out.println("z = " + z);
                break;




















        }











    }


}
