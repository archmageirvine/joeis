package irvine.oeis.a051;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A051296 INVERT transform of factorial numbers.
 * @author Sean A. Irvine
 */
public class A051296 extends CachedSequence {

  /** Construct the sequence. */
  public A051296() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    Z f = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      f = f.multiply(k);
      sum = sum.add(f.multiply(a(n - k)));
    }
    return sum;
  }
}
