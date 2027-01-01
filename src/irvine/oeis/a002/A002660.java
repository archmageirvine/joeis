package irvine.oeis.a002;

import irvine.math.z.Z;
import irvine.oeis.a000.A000203;

/**
 * A002660 a(n) = Sum_{d|n, d &lt;= 3} d^2 + 3*Sum_{d|n, d&gt;3} d.
 * @author Sean A. Irvine
 */
public class A002660 extends A000203 {

  @Override
  public Z a(final Z n) {
    return super.a(n).multiply(3).subtract(n.isEven() ? 4 : 2);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
