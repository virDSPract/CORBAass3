import CalcApp.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import java.util.Scanner;

public class Client {
    public static void main(String args[]) {
        try {
            ORB orb = ORB.init(args, null);

            org.omg.CORBA.Object objRef =
                orb.resolve_initial_references("NameService");

            NamingContextExt ncRef =
                NamingContextExtHelper.narrow(objRef);

            Calculator obj =
                CalculatorHelper.narrow(ncRef.resolve_str("ABC"));

            Scanner sc = new Scanner(System.in);

            System.out.println("1.Add 2.Sub 3.Mul 4.Div");
            int ch = sc.nextInt();

            System.out.print("Enter two numbers: ");
            double a = sc.nextDouble();
            double b = sc.nextDouble();

            if (ch == 1)
                System.out.println("Result = " + obj.add(a, b));
            else if (ch == 2)
                System.out.println("Result = " + obj.sub(a, b));
            else if (ch == 3)
                System.out.println("Result = " + obj.mul(a, b));
            else if (ch == 4)
                System.out.println("Result = " + obj.div(a, b));

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
