package irvine.oeis.a023;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A023423 Generalized Catalan Numbers x^2*A(x)^2 -(1-x+x^2+x^3+x^4+x^5+x^6)*A(x) + 1 =0.
 * @author Sean A. Irvine
 */
public class A023423 extends CachedSequence {

  /** Construct the sequence. */
  public A023423() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = a(n - 1);
    for (int k = 5; k <= n - 2; ++k) {
      sum = sum.add(a(k).multiply(a(n - 2 - k)));
    }
    return sum;
  }
}
