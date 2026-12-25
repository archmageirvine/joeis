package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Quotient of formal power series with coefficients from shifted Beatty sequences.
 * @author Gregory Morse
 */
public class GroupedBeattyQuotient extends Sequence0 {

  private final CR mNumerator;
  private final CR mDenominator;
  private final boolean mAlternating;
  private final List<Z> mQuotient = new ArrayList<>();
  private final List<Z> mDivisor = new ArrayList<>();

  /**
   * Construct the series of floors of positive irrational multiples.
   * @param numerator numerator slope, or null for the constant series 1
   * @param denominator denominator slope strictly between 1 and 2
   * @param alternating substitute -x for x in the quotient
   */
  protected GroupedBeattyQuotient(final CR numerator, final CR denominator, final boolean alternating) {
    mNumerator = numerator;
    mDenominator = denominator;
    mAlternating = alternating;
  }

  private Z floorMultiple(final CR slope, final long multiplier) {
    final CR value = slope.multiply(multiplier);
    for (int bits = 16; ; bits *= 2) {
      final Z approximate = value.getApprox(-bits);
      // The exact scaled value lies strictly within one unit of the approximation.
      final Z lower = approximate.subtract(1).shiftRight(bits);
      if (lower.equals(approximate.add(1).shiftRight(bits))) {
        return lower;
      }
    }
  }

  @Override
  public Z next() {
    final int n = mQuotient.size();
    mDivisor.add(floorMultiple(mDenominator, n + 1L));
    Z value = mNumerator == null ? (n == 0 ? Z.ONE : Z.ZERO) : floorMultiple(mNumerator, n + 1L);
    for (int k = 1; k <= n; ++k) {
      value = value.subtract(mDivisor.get(k).multiply(mQuotient.get(n - k)));
    }
    mQuotient.add(value);
    return mAlternating && (n & 1) != 0 ? value.negate() : value;
  }
}
