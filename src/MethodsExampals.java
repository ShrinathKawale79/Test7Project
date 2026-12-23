public class MethodsExampals {

    //User Define Method
    //Static Method
    //addition multipal times to use this method
    //if multiple time addition in case you have to use this method..
    static void addition(int x, int y) //User Define method............01
    {
        int z = x + y;  //Reusable Code
        System.out.println("Result = " + z);
    }

    public static void main(String[] args) { //System Method............02
        addition(12, 23);
        addition(45, 56);
        addition(67, 23);
        addition(89, 23);
        addition(55, 55);
        addition(65, 56);
        addition(02, 45);
        addition(556458, 54545);
        addition(-4545, -4584);
        addition(84, 845);
        addition(851, 4545);
        addition(79,97);

    }
}
//.........Notes:-
//Type of methods
//1.predefine/system define method..//print,println
//2.User define method There are Two Types 1.static method & dynamic method
//1..static method=a method declared with static keyword....//static void test (){}
//2..A method declared without static keyword....//void test (){}...non static
//3..Multiple Addition Data you have use this method to easy calculate not individualy