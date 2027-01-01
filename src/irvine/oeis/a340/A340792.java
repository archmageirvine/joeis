package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a038.A038548;

/**
 * A340792 List in which n appears ceiling(d(n)/2) = A038548(n) times, where d(n) is the number of divisors of n.
 * @author Gregory Morse
 */
public class A340792 extends Sequence1 {

  private final A038548 mCounts = new A038548();
  private long mN = 0;
  private long mRemaining = 0;

  @Override
  public Z next() {
    if (mRemaining == 0) {
      ++mN;
      mRemaining = mCounts.next().longValueExact();
    }
    --mRemaining;
    return Z.valueOf(mN);
  }
}
