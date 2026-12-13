package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a005.A005179;

/**
 * A355649 a(1) = a(2) = 1; for n &gt; 2, a(n) is the smallest positive number that has the same number of divisors as the sum a(n-2) + a(n-1).
 * @author Gregory Morse
 */
public class A355649 extends Sequence1 {

  private final A005179 mMinimum = new A005179();
  private Z mOlder = Z.ONE;
  private Z mPrevious = Z.ONE;
  private int mN = 0;

  @Override
  public Z next() {
    if (++mN > 2) {
      final Z value = mMinimum.a(Functions.SIGMA0.z(mOlder.add(mPrevious)));
      mOlder = mPrevious;
      mPrevious = value;
    }
    return mPrevious;
  }
}
