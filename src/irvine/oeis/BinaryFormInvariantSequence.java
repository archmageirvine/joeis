package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Dimensions of the graded invariants of a binary form.
 * @author Gregory Morse
 */
public class BinaryFormInvariantSequence extends Sequence0 {

  private final int mDegree;
  private final int mStep;
  private int mN = -1;

  /**
   * Count polynomial invariants of the specified form degree.
   * @param degree degree of the binary form
   * @param step spacing of the polynomial degrees
   */
  protected BinaryFormInvariantSequence(final int degree, final int step) {
    mDegree = degree;
    mStep = step;
  }

  @Override
  public Z next() {
    final int n = Math.multiplyExact(++mN, mStep);
    final int twice = Math.multiplyExact(n, mDegree);
    if ((twice & 1) != 0) {
      return Z.ZERO;
    }
    final int center = twice / 2;
    final Z[] coefficients = new Z[center + 1];
    Arrays.fill(coefficients, Z.ZERO);
    coefficients[0] = Z.ONE;
    // The central coefficient of (1-q) times the Gaussian binomial.
    // The factors 1-q cancel, leaving denominator parts 2 through mDegree.
    for (int k = 2; k <= mDegree; ++k) {
      for (int j = k; j <= center; ++j) {
        coefficients[j] = coefficients[j].add(coefficients[j - k]);
      }
    }
    for (int k = 1; k <= mDegree; ++k) {
      final int shift = n + k;
      for (int j = center; j >= shift; --j) {
        coefficients[j] = coefficients[j].subtract(coefficients[j - shift]);
      }
    }
    return coefficients[center];
  }
}
