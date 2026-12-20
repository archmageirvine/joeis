package irvine.oeis.a014;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A014668 a(1) = 1, a(n) = Sum_{k=1..n-1} Sum_{d|k} a(d).
 * @author Sean A. Irvine
 */
public class A014668 extends CachedSequence {

  /** Construct the sequence. */
  public A014668() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      sum = sum.add(a(k + 1).multiply(n / (k + 1)));
    }
    return sum;
  }
}
