package irvine.oeis.triangle;

import java.util.function.Function;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Numerator coefficients of the generating functions of the successive iterate coefficients.
 * @author Gregory Morse
 */
public class IterationNumeratorTriangle extends Triangle {

  private final IterationTransformTriangle mSource;
  private final int mFirstIteration;

  /**
   * Construct the triangle.
   * @param offset sequence offset
   * @param source substitution series
   * @param firstIteration first iterate included in the generating function
   */
  public IterationNumeratorTriangle(final int offset, final IterationTransformTriangle source, final int firstIteration) {
    setOffset(offset);
    hasRAM(true);
    mSource = source;
    mFirstIteration = firstIteration;
  }

  /**
   * Get entries immediately to the left of the diagonal.
   * @param firstColumn column of the initial entry
   * @param offset index of the initial entry
   * @return the indexed subdiagonal
   */
  public Function<Long, Z> subdiagonal(final int firstColumn, final int offset) {
    return n -> {
      final int k = Math.toIntExact(n - offset + firstColumn);
      return get(k + 1, k);
    };
  }

  @Override
  protected Z compute(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      final Z term = Binomial.binomial(n + 1, j).multiply(mSource.iterationCoefficient(mFirstIteration + k - j, n + 1));
      sum = (j & 1) == 0 ? sum.add(term) : sum.subtract(term);
    }
    return sum;
  }
}
