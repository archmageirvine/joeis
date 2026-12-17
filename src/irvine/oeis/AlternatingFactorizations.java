package irvine.oeis;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * Alternating products of weakly increasing multiplicative partitions.
 * @author Gregory Morse
 */
public class AlternatingFactorizations extends Sequence1 {

  /** Conditions on the alternating product. */
  public enum Mode {
    /** Integral. */
    INTEGER,
    /** Integral reciprocal. */
    RECIPROCAL,
    /** Distinct values. */
    DISTINCT,
    /** Distinct values for odd lengths. */
    ODD_DISTINCT
  }

  private final Mode mMode;
  private final boolean mSquare;
  private final Set<Long> mSeen = new HashSet<>();
  private long mN = 0;

  /**
   * Construct the sequence.
   * @param mode counting rule
   * @param square factor the square of the index
   */
  protected AlternatingFactorizations(final Mode mode, final boolean square) {
    mMode = mode;
    mSquare = square;
  }

  private long count(final long[] divisors, final int first, final long rest, final long top, final long bottom, final boolean odd) {
    // Finish with the entire remainder as the last factor.
    final long num = odd ? top * rest : top;
    final long den = odd ? bottom : bottom * rest;
    long total = 0;
    switch (mMode) {
      case INTEGER:
        total = num % den == 0 ? 1 : 0;
        break;
      case RECIPROCAL:
        total = den % num == 0 ? 1 : 0;
        break;
      default:
        // num * den is fixed, so the numerator alone determines the ratio.
        if (odd || mMode == Mode.DISTINCT) {
          mSeen.add(num);
        }
        break;
    }
    for (int j = first; j < divisors.length; ++j) {
      final long d = divisors[j];
      final long q = rest / d;
      if (q < d) {
        break;
      }
      if (q * d == rest) {
        total = Math.addExact(total, count(divisors, j, q, odd ? top * d : top, odd ? bottom : bottom * d, !odd));
      }
    }
    return total;
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return mMode == Mode.ODD_DISTINCT ? Z.ZERO : Z.ONE;
    }
    final long n = mSquare ? Math.multiplyExact(mN, mN) : mN;
    final long[] divisors = Arrays.stream(Jaguar.factor(n).divisorsSorted()).mapToLong(Z::longValueExact).toArray();
    mSeen.clear();
    final long total = count(divisors, 1, n, 1, 1, true);
    return Z.valueOf(mMode == Mode.DISTINCT || mMode == Mode.ODD_DISTINCT ? mSeen.size() : total);
  }
}
