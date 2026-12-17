package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A341020 INVERT transform of the binary weight.
 * @author Georg Fischer
 */
public class A341020 extends CachedSequence {

  /** Construct the sequence. */
  public A341020() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    for (int j = values().size() + getOffset(); j < n; ++j) {
      a(j);
    }
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(a(n - k).multiply(Long.bitCount(k)));
    }
    return sum;
  }
}
