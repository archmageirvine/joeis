package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A292778 INVERT transform of double factorials.
 * @author Georg Fischer
 */
public class A292778 extends CachedSequence {

  /** Construct the sequence. */
  public A292778() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    Z fa = Z.ONE;
    Z fb = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      if (k > 1) {
        final Z t = fa.multiply(k);
        fa = fb;
        fb = t;
      }
      sum = sum.add(fb.multiply(a(n - k)));
    }
    return sum;
  }
}
