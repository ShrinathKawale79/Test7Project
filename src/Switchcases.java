public class Switchcases {

    public static void main(String[] args) {
        // switch cases
       String cases = "Add";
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


        //if you have not write break in the last of case so further case (next case)is show
        //break is compalsary after the case

    }
}
