package irvine.oeis.a326;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A326699 Numerator of the average position of a 1 in the reversed binary expansion of n.
 * @author Gregory Morse
 */
public class A326699 extends Sequence1 {

  private long mN = 0;

  protected Q average() {
    long sum = 0;
    for (long k = ++mN; k != 0; k &= k - 1) {
      sum += 1 + Long.numberOfTrailingZeros(k);
    }
    return new Q(sum, Long.bitCount(mN));
  }

  @Override
  public Z next() {
    return average().num();
  }
}
