package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A088512 Number of partitions of n into two parts whose xor-sum is n.
 * @author Georg Fischer
 */
public class A088512 extends CachedSequence {

  // a(2*n) = a(n), a(2*n + 1) = 2*a(n) + 1.

  /** Construct the sequence. */
  public A088512() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    final int half = n / 2;
    if (n < 2) {
      return Z.ZERO;
    }
    return ((n & 1) == 0)
      ? a(half)
      : a(half).multiply2().add(1);
  }
}
