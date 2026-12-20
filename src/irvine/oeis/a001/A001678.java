package irvine.oeis.a001;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A001678 Number of series-reduced planted trees with n nodes.
 * @author Sean A. Irvine
 */
public class A001678 extends CachedSequence {

  private final CachedSequence mWeights = new CachedSequence(1, index -> {
    Z sum = index.isEven() ? Z.TWO : Z.ZERO;
    for (final Z d : Jaguar.factor(index).divisors()) {
      if (d.compareTo(Z.TWO) > 0) {
        sum = sum.add(d.multiply(a(d.add(1))));
      }
    }
    return sum;
  });

  /** Construct the sequence. */
  public A001678() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 3) {
      return n == 2 ? Z.ONE : Z.ZERO;
    }
    // A(x)/x^2 = 1/(1-x^2) * Product_{k>=3} (1-x^k)^(-a(k+1)).
    // Taking the logarithmic derivative avoids a fixed truncation order.
    Z sum = Z.ZERO;
    for (int k = 2; k <= n - 2; ++k) {
      sum = sum.add(mWeights.a(k).multiply(a(n - k)));
    }
    return sum.divide(n - 2);
  }
}
