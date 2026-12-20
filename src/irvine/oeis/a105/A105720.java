package irvine.oeis.a105;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A105720 Triangular matchstick numbers in the class of prime numbers: sum of n-th and next n primes.
 * @author Gregory Morse
 */
public class A105720 extends Sequence1 {

  private final A000040 mLeft = new A000040();
  private final A000040 mRight = new A000040();
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    if (!mSum.isZero()) {
      mSum = mSum.subtract(mLeft.next());
    }
    mSum = mSum.add(mRight.next()).add(mRight.next());
    return mSum;
  }
}
