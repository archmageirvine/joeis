package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Unordered orthogonal pairs of vectors whose coordinates have two possible values.
 * @author Gregory Morse
 */
public final class OrthogonalBinaryVectors {
  private OrthogonalBinaryVectors() { }

  /**
   * Count orthogonal pairs of length n(a+b) with entries -a and b.
   * @param n positive length multiplier
   * @param a positive magnitude of the negative entry
   * @param b positive entry, coprime to a
   * @return count
   */
  public static Z count(final int n, final int a, final int b) {
    final long length = (a + (long) b) * n;
    Z total = Z.ZERO;
    for (int j = 0; j <= n; ++j) {
      // For dot product zero, a*bothNegative + b*bothPositive = a*b*n.
      final long bothPositive = (long) a * j;
      final long bothNegative = (long) b * (n - j);
      final long mixed = length - bothPositive - bothNegative;
      total = total.add(Binomial.binomial(length, bothPositive)
        .multiply(Binomial.binomial(length - bothPositive, bothNegative)).shiftLeft(mixed - 1));
    }
    // Swapping the two nonzero orthogonal vectors acts freely.
    return total;
  }

  /** Reduced fractions in (0,1] in denominator, then numerator order. */
  public static final class ByRatio {
    private final List<Q> mRatios = new ArrayList<>();
    private long mNumerator = 0;
    private long mDenominator = 1;

    /**
     * Count for an indexed ratio.
     * @param index one-based index of the magnitude ratio
     * @param n positive length multiplier
     * @return count
     */
    public Z count(final int index, final int n) {
      while (mRatios.size() < index) {
        if (++mNumerator > mDenominator) {
          ++mDenominator;
          mNumerator = 1;
        }
        if (Functions.GCD.l(mNumerator, mDenominator) == 1) {
          mRatios.add(new Q(mNumerator, mDenominator));
        }
      }
      final Q q = mRatios.get(index - 1);
      return OrthogonalBinaryVectors.count(n, q.num().intValueExact(), q.den().intValueExact());
    }
  }
}
