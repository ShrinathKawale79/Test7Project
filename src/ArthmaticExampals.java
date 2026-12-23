public class ArthmaticExampals {

    public static void main(String[] args) {


        int a = 45;
        int b = 6;
        int c;

        System.out.println("Arthmatic Operation");

        System.out.println("result = " + (a - b));

        c = a + b;//Addition
        System.out.println(c);

        c = a - b;// Sbstraction
        System.out.println(c);

        c = a * b;// multiplication
        System.out.println(c);
        c = a / b;//divide
        System.out.println(c);
        c = a % b;// percentage
        System.out.println(c);

        System.out.println("...division - when operand is float/double...");

        float d = a / b;
        System.out.println("d = a/b = " + d);
        System.out.println(d);
        System.out.println("=====================================================");

        float e = 45.0f;
        float f = 6.0f;

        d = e / f;
        System.out.println("d = e/f = " + d);
        System.out.println("e/f = " + d);



        d = e / b;
        System.out.println("e/b = " + d);

        d = e % f;
        System.out.println("e%f = " + d);

        c = (int) (e / f);
        System.out.println("(int) (e/f) = " + c);

        System.out.println("...ipre/post increment/decrement....");

        //pre increment

        int j = 566;
        System.out.println("j = " + j);
        System.out.println("++j = " + (++j));

        //post increment

        int h = 566;
        System.out.println("h = " + h);
        System.out.println("h++ = " + (h++));
        System.out.println("h = " + h);

        int k = 456;
        int l = 2;
        int z;

        z = ++k + l;
        System.out.println("z = " + (z));

        int p = 456;
        int q = 2;
        int y;

        y = ++p + q;
        System.out.println("y = " + y);

        y = (p++) + q;
        System.out.println("y = " + y);

        q = 45;

        int s = ++q;
        System.out.println("s = " + s);

        l = 45;
        s = l++;
        System.out.println("s = " + s);


    }
}
