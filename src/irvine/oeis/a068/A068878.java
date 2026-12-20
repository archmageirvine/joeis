package irvine.oeis.a068;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A068878 Denominators of nonzero terms in the expansion of sin(x)+exp(x)-1-2*x.
 * @author Sean A. Irvine
 */
public class A068878 extends Sequence1 {

  private int mN = 1;

  @Override
  public Z next() {
    // At degrees 3 mod 4 the coefficients cancel; at 1 mod 4 they double.
    if ((++mN & 3) == 3) {
      ++mN;
    }
    final Z f = Functions.FACTORIAL.z(mN);
    return (mN & 3) == 1 ? f.divide2() : f;
  }
}
