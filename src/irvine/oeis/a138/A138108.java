package irvine.oeis.a138;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A138108 Triangle read by rows: T(n,k) = n! * [t^n*x^k] x^(n+1) * exp(x*t) / (x-t), 0 &lt;= k &lt;= 2*n.
 * @author Sean A. Irvine
 */
public class A138108 extends Sequence0 {

  private int mN = 0;
  private int mM = -1;

  @Override
  public Z next() {
    if (++mM > 2 * mN) {
      ++mN;
      mM = 0;
    }
    // Taking t^j from the exponential leaves x^(2j) after extracting t^n.
    return (mM & 1) == 0 ? Functions.FACTORIAL.z(mN).divide(Functions.FACTORIAL.z(mM / 2)) : Z.ZERO;
  }
}
