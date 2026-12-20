package irvine.oeis.a004;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A004065 Define predecessors of n, P(n), to consist of numbers whose binary representation is obtained from that of n by replacing 10 with 01 or changing a final 1 to a 0; then a(0)=1, a(n) = Sum a(P(n)), n&gt;0.
 * @author Sean A. Irvine
 */
public class A004065 extends CachedSequence {

  private static final int INITIAL_MASK = 3 << 30;
  private static final int INITIAL_MATCH = 1 << 31;

  /** Construct the sequence. */
  public A004065() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    final int binary = n;
    for (int mask = INITIAL_MASK, match = INITIAL_MATCH; mask != 0; mask >>>= 1, match >>>= 1) {
      if ((binary & mask) == match) {
        final int p = binary ^ mask;
        sum = sum.add(a(p));
      }
    }
    return sum;
  }
}
