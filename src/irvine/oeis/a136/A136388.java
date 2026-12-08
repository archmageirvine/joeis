package irvine.oeis.a136;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A136388 Triangle read by rows of coefficients of Chebyshev-like polynomials P_{n,2}(x) with 0 omitted (exponents in increasing order).
 * P_{n,2}(x) with 0 omitted (exponents in increasing order).
 * @author Gregory Morse
 */
public class A136388 extends BaseTriangle {

  private final int mExtra;

  protected A136388(final int extra) {
    super(extra, extra, 0, n -> Math.min((n + extra) / 2, n) + 1);
    mExtra = extra;
  }

  /** Construct the sequence. */
  public A136388() {
    this(2);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final int r = Math.min(n / 2, n - mExtra) - k;
    final int pairs = n - r - mExtra;
    // Choose r elements to omit, at most one from each pair.
    Z sum = Z.ZERO;
    for (int j = Math.max(0, r - pairs); j <= Math.min(r, mExtra); ++j) {
      sum = sum.add(Binomial.binomial(mExtra, j).multiply(Binomial.binomial(pairs, r - j)).shiftLeft(pairs - r + j));
    }
    return (r & 1) == 0 ? sum : sum.negate();
  }
}
