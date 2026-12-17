package irvine.oeis.a073;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A073063 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} L(n)*A(x^n)*x^n/n ) where L(n) = n-th Lucas number.
 * @author Sean A. Irvine
 */
public class A073063 extends CachedSequence {

  /** Construct the sequence. */
  public A073063() {
    super(0);
  }

  protected Z weight(final int k) {
    return Functions.LUCAS.z(k);
  }

  // Coefficients of x*A'(x)/A(x).
  private final CachedSequence mLog = new CachedSequence(1) {
    @Override
    protected Z compute(final Z index) {
      final int n = index.intValueExact();
      Z sum = Z.ZERO;
      for (int k = 1; k <= n; ++k) {
        if (n % k == 0) {
          sum = sum.add(A073063.this.a(n / k - 1).multiply(n / k).multiply(weight(k)));
        }
      }
      return sum;
    }
  };

  @Override
  protected Z compute(final Z index) {
    if (index.isZero()) {
      return Z.ONE;
    }
    final int n = index.intValueExact();
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(mLog.a(k).multiply(a(n - k)));
    }
    return sum.divide(n);
  }
}
