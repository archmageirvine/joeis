package irvine.oeis.a023;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A023431 Generalized Catalan Numbers x^3*A(x)^2 + (x-1)*A(x) + 1 =0.
 * @author Sean A. Irvine
 */
public class A023431 extends CachedSequence {

  /** Construct the sequence. */
  public A023431() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = a(n - 1);
    for (int k = 0; k <= n - 3; ++k) {
      sum = sum.add(a(k).multiply(a(n - 3 - k)));
    }
    return sum;
  }
}
