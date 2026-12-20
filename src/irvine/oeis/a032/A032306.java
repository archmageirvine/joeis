package irvine.oeis.a032;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A032306 Number of rooted trees with leaves of 2 colors where any 2 subtrees extending from the same node have a different number of nodes.
 * @author Sean A. Irvine
 */
public class A032306 extends CachedSequence {

  private final CachedSequence mLogDerivative = new CachedSequence(1, index -> {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(index).divisors()) {
      final Z e = index.divide(d);
      sum = sum.signedAdd(e.isOdd(), d.multiply(a(d).pow(e)));
    }
    return sum;
  });

  /** Construct the sequence. */
  public A032306() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.TWO;
    }
    // A(x) = x + x*P(x), P(x) = Product_{k>=1} (1 + a(k)*x^k).
    // Compare coefficients in x*P'(x) = P(x)*(x*P'(x)/P(x)).
    Z sum = mLogDerivative.a(n - 1);
    for (int k = 1; k < n - 1; ++k) {
      sum = sum.add(mLogDerivative.a(k).multiply(a(n - k)));
    }
    return sum.divide(n - 1);
  }
}
