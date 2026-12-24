package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087913 Greatest number less than n such that the number of prime factors is one less than that of n; a(1)=0.
 * @author Sean A. Irvine
 */
public class A087913 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ZERO;
    }
    final long s = Functions.BIG_OMEGA.l(mN) - 1;
    long m = mN;
    while (Functions.BIG_OMEGA.l(--m) != s) {
      // do nothing
    }
    return Z.valueOf(m);
  }
}
