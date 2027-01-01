package irvine.oeis.a233;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003285;

/**
 * A233423 Values of n at which the period of the continued fraction for sqrt(n) is nondecreasing.
 * @author Gregory Morse
 */
public class A233423 extends Sequence1 {

  private final A003285 mPeriods = new A003285();
  private long mN = 0;
  private Z mMax = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      final Z period = mPeriods.next();
      ++mN;
      if (period.compareTo(mMax) >= 0) {
        mMax = period;
        return Z.valueOf(mN);
      }
    }
  }
}
