package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import irvine.math.z.Z;

/**
 * Substitution with truncation after each step, increasing the retained degree by one.
 * @author Gregory Morse
 */
public class TruncatedIterationTriangle extends Triangle {
  private final IterationTransformTriangle mSource;
  private final int mShift;
  private final List<Z[]> mPolynomials = new ArrayList<>();

  /**
   * Construct the triangle.
   * @param offset sequence offset
   * @param source substitution series
   */
  public TruncatedIterationTriangle(final int offset, final IterationTransformTriangle source) {
    this(offset, source, 0);
  }

  /**
   * Construct the triangle with initial monomial x^(shift+1).
   * @param offset sequence offset
   * @param source substitution series
   * @param shift initial degree minus one
   */
  public TruncatedIterationTriangle(final int offset, final IterationTransformTriangle source, final int shift) {
    setOffset(offset);
    hasRAM(true);
    mSource = source;
    mShift = shift;
    mPolynomials.add(new Z[] {Z.ONE});
  }

  @Override
  protected Z compute(final int n, final int k) {
    while (mPolynomials.size() <= n) {
      final int row = mPolynomials.size();
      final Z[] previous = mPolynomials.get(row - 1);
      final Z[] next = new Z[row + 1];
      for (int j = 0; j <= row; ++j) {
        Z sum = Z.ZERO;
        for (int i = 0; i <= Math.min(j, row - 1); ++i) {
          final Z c = mSource.substitutionCoefficient(j + mShift, i + mShift);
          if (!c.isZero()) {
            sum = sum.add(c.multiply(previous[i]));
          }
        }
        next[j] = sum;
      }
      mPolynomials.add(next);
    }
    return mPolynomials.get(n)[k];
  }

  /**
   * Get the highest retained coefficient after n steps.
   * @param n number of substitutions
   * @return coefficient of x^(n+shift+1)
   */
  public Z diagonal(final long n) {
    final int k = Math.toIntExact(n);
    return get(k, k);
  }

  /**
   * Get a fixed subdiagonal.
   * @param gap row minus column
   * @param offset index of its first term
   * @return the indexed subdiagonal
   */
  public Function<Long, Z> offDiagonal(final int gap, final int offset) {
    return n -> {
      final int k = Math.toIntExact(n - offset);
      return get(k + gap, k);
    };
  }
}
