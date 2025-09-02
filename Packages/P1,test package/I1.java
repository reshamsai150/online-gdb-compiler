//12-08-25 --->2

package pa1;
import java.util.*;
public interface I1
{
        float m2(int a);
        default int m3(double a)
	{
		System.out.print(a);
		return pa1.B.sc.nextInt();
	}
}



















