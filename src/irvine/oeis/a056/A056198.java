package irvine.oeis.a056;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A056198 Defined by Product 1/(1-x^k)^a_k, k=1..infinity = 1+x+2*Sum(a_k*x^k, k=2..infinity).
 * @author Sean A. Irvine
 */
public class A056198 extends CachedSequence {

  /** Construct the sequence. */
  public A056198() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    if (n <= 2) {
      return index;
    }
    // Logarithmically differentiate the product. With the published seeds
    // its coefficients start 1, 1, 3 and are 2*a(k) only for k >= 3.
    Z sum = Z.ZERO;
    for (int d = 1; d < n; ++d) {
      final Z weight = a(d).multiply(d);
      for (int k = n - d; k >= 0; k -= d) {
        final Z c = k < 2 ? Z.ONE : k == 2 ? Z.THREE : a(k).multiply2();
        sum = sum.add(weight.multiply(c));
      }
    }
    return sum.divide(n);
  }
}
