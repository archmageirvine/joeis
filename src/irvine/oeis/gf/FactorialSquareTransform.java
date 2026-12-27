package irvine.oeis.gf;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;

/**
 * Exponentials and reciprocals of series in the basis x^n/(n!)^2.
 * @author Gregory Morse
 */
public class FactorialSquareTransform extends CachedSequence {

  private final DirectSequence mSource;
  private final boolean mExponential;

  /**
   * Choose the transformation of a series with constant coefficient 1.
   * @param source factorial-square coefficients
   * @param exponential true for exp(source - 1), false for 1 / source(-x)
   */
  public FactorialSquareTransform(final Sequence source, final boolean exponential) {
    super(0);
    mSource = DirectSequence.create(source);
    mExponential = exponential;
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      final Z coefficient = mExponential
        ? Binomial.binomial(n, k).multiply(Binomial.binomial(n - 1, k - 1))
        : Binomial.binomial(n, k).square();
      sum = sum.signedAdd(mExponential || (k & 1) != 0, coefficient.multiply(mSource.a(k)).multiply(a(n - k)));
    }
    return sum;
  }
}
