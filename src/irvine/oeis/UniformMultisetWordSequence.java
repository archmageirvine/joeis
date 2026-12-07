package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts equal-multiplicity words with unequal neighbors up to relabeling.
 * @author Gregory Morse
 */
public class UniformMultisetWordSequence extends AbstractSequence {

  /** Choice of dimensions for the enumeration. */
  public enum Layout {
    /** Fix the multiplicity and vary the alphabet size. */
    MULTIPLICITY,
    /** Fix the alphabet size and vary the multiplicity. */
    ALPHABET,
    /** Read the multiplicity and alphabet-size table by antidiagonals. */
    ANTIDIAGONAL,
    /** Vary the length, summing over the compatible multiplicities. */
    LENGTH
  }

  private final Layout mLayout;
  private final int mFixed;
  private final boolean mCyclic;
  private int mN;
  private int mRow = 0;
  private int mCol = 1;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param layout enumeration of multiplicity and alphabet size
   * @param fixed fixed dimension, if applicable
   * @param cyclic require the last and first letters to differ as well
   */
  public UniformMultisetWordSequence(final int offset, final Layout layout, final int fixed, final boolean cyclic) {
    super(offset);
    mN = offset - 1;
    mLayout = layout;
    mFixed = fixed;
    mCyclic = cyclic;
  }

  private static Z moment(final int r, final int k, final int shift) {
    // P = L_(r-1)^(1) satisfies x P'' + (2-x) P' + (r-1) P = 0.
    // E_m = P^(k-m) (P')^m, with coefficients in the x^j / j! basis.
    final int d = r - 1;
    final Z p = Z.valueOf(r);
    final Z derivative = Z.valueOf(-((long) r * d / 2));
    Z[] prev = new Z[k + 1];
    Z[] next = new Z[k + 1];
    for (int m = 0; m <= k; ++m) {
      prev[m] = p.pow(k - m).multiply(derivative.pow(m));
    }
    Z weight = Functions.FACTORIAL.z(shift);
    Z total = prev[0].multiply(weight);
    final int degree = Math.multiplyExact(d, k);
    for (int j = 1; j <= degree; ++j) {
      for (int m = 0; m <= k; ++m) {
        Z v = m < k ? prev[m + 1].multiply((long) j * (k - m)) : Z.ZERO;
        if (m > 0) {
          v = v.add(prev[m].multiply((long) m * j)).subtract(next[m - 1].multiply((long) m * d));
        }
        next[m] = v.divide(j + 2L * m);
      }
      weight = weight.multiply((long) j + shift).divide(j);
      total = total.add(next[0].multiply(weight));
      final Z[] swap = prev;
      prev = next;
      next = swap;
    }
    return ((d & k & 1) == 0 ? total : total.negate()).divide(p.pow(shift));
  }

  static Z count(final int repetitions, final int alphabet, final boolean cyclic) {
    if (repetitions == 0 || alphabet == 0) {
      return Z.ONE;
    }
    if (alphabet == 1) {
      return cyclic || repetitions > 1 ? Z.ZERO : Z.ONE;
    }
    if (repetitions == 1) {
      return Z.ONE;
    }
    // The block inclusion-exclusion polynomial is (-1)^(r-1) x P/r.
    // The circular formula uses r/x times its kth power and divides by (k-1)!;
    // the linear formula uses the kth power and divides by k!.
    final int shift = cyclic ? alphabet - 1 : alphabet;
    return moment(repetitions, alphabet, shift).divide(Functions.FACTORIAL.z(shift));
  }

  private Z byLength(final int length) {
    if (length == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int r = 1; r <= length / r; ++r) {
      if (length % r == 0) {
        final int k = length / r;
        sum = sum.add(count(r, k, mCyclic));
        if (r != k) {
          sum = sum.add(count(k, r, mCyclic));
        }
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    ++mN;
    switch (mLayout) {
      case MULTIPLICITY:
        return count(mFixed, mN, mCyclic);
      case ALPHABET:
        return count(mN, mFixed, mCyclic);
      case ANTIDIAGONAL:
        if (mCol == 1) {
          mCol = mRow + 1;
          mRow = 1;
        } else {
          ++mRow;
          --mCol;
        }
        return count(mRow, mCol, mCyclic);
      default:
        return byLength(mN);
    }
  }
}
