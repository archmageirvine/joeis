package irvine.oeis.a032;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A032307 Shifts left 2 places under "EFK" (unordered, size, unlabeled) transform.
 * @author Sean A. Irvine
 */
public class A032307 extends CachedSequence {

  /** Construct the sequence. */
  public A032307() {
    super(1);
  }

  // Coefficients of x B'(x)/B(x), where B(x) = product (1 + a(k) x^k).
  private final CachedSequence mLogDerivative = new CachedSequence(1, Integer.class, n -> {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final int j = n / d.intValue();
      sum = sum.signedAdd((j & 1) != 0, a(d).pow(j).multiply(d));
    }
    return sum;
  });

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 2;
    if (n <= 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(mLogDerivative.a(k).multiply(a(n + 2 - k)));
    }
    return sum.divide(n);
  }
}
