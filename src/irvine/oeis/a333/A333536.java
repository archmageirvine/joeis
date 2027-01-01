package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a295.A295084;

/**
 * A333536 Number of sqrt(n-1)-smooth numbers &lt;= n.
 * @author Gregory Morse
 */
public class A333536 extends A295084 {

  private long mN;

  @Override
  public Z next() {
    final Z count = super.next();
    final long p = Functions.GPF.l(++mN);
    return mN == 1 ? Z.ZERO : p == mN / p ? count.subtract(p) : count;
  }
}
