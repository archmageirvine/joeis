package irvine.oeis.a023;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A023426 a(n) = a(n-1) + Sum_{k=0..n-4} a(k)*a(n-4-k), a(0) = 1. Generalized Catalan Numbers.
 * @author Sean A. Irvine
 */
public class A023426 extends CachedSequence {

  /** Construct the sequence. */
  public A023426() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = a(n - 1);
    for (int k = 0; k <= n - 4; ++k) {
      sum = sum.add(a(k).multiply(a(n - 4 - k)));
    }
    return sum;
  }
}
