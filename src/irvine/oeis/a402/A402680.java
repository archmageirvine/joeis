package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402680 Number of two-digit Brazilian representations of n as aa_b, with 1 &lt; a &lt; b &lt; n-1.
 * @author Sean A. Irvine
 */
public class A402680 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    if (++mN <= 2) {
      return Z.ZERO;
    }
    final Z n = Z.valueOf(mN);
    final long r = Functions.SQRT.l(mN);
    final long s = Functions.SQRT.l(4 * mN + 1);
    final int correction;
    if (r * r == mN) {
      correction = 3;
    } else if (s * s == 4 * mN + 1) {
      correction = 4;
    } else {
      correction = 2;
    }
    return Functions.SIGMA0.z(n).subtract(correction).divide2();
  }
}
