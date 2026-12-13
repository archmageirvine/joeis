package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a062.A062327;

/**
 * A332312 Numbers k such that k and k + 1 have the same number of divisors in Gaussian integers.
 * @author Gregory Morse
 */
public class A332312 extends Sequence1 {

  private final Sequence mDivisors = new A062327();
  private Z mPrevious = mDivisors.next();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      final Z previous = mPrevious;
      mPrevious = mDivisors.next();
      if (previous.equals(mPrevious)) {
        return Z.valueOf(mN);
      }
    }
  }
}
