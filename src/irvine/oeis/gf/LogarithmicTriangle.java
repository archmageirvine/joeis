package irvine.oeis.gf;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * Coefficients of the logarithmic generating function
 * Sum_{k &gt;= 1} x^k/k Sum_{j=0..k} T(k,j) x^j.
 * @author Gregory Morse
 */
public abstract class LogarithmicTriangle extends CachedSequence {

  /** Construct the sequence. */
  protected LogarithmicTriangle() {
    super(1);
  }

  /**
   * Return the triangle entry.
   * @param k row
   * @param j column
   * @return T(k,j)
   */
  protected abstract Z entry(int k, int j);

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    Z sum = Z.ONE; // T(n,0) = 1
    for (int j = 1; j <= n / 2; ++j) {
      final Z[] term = entry(n - j, j).multiply(n).divideAndRemainder(Z.valueOf(n - j));
      if (!term[1].isZero()) {
        throw new ArithmeticException("Nonintegral triangle contribution");
      }
      sum = sum.add(term[0]);
    }
    return sum;
  }
}
