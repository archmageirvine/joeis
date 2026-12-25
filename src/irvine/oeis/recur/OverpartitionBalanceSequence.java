package irvine.oeis.recur;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a015.A015128;

/**
 * Counts overpartitions by the difference between numbers of unmarked and marked parts.
 * @author Gregory Morse
 */
public class OverpartitionBalanceSequence extends Sequence0 {

  private final int mDifference;
  private final A015128 mTotal = new A015128();
  private Z[] mCoefficients = {};
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param difference zero for equality, otherwise the minimum positive difference
   */
  protected OverpartitionBalanceSequence(final int difference) {
    mDifference = difference;
  }

  private void expand(final int limit) {
    final Z[] counts = new Z[limit];
    final Z[] den = new Z[limit];
    Arrays.fill(counts, Z.ZERO);
    Arrays.fill(den, Z.ZERO);
    den[0] = Z.ONE;
    for (int k = 0; ; ++k) {
      final long shift = (long) k * (k + (mDifference == 0 ? 3 : 1)) / 2;
      if (shift >= limit) {
        break;
      }
      if (mDifference == 2) {
        for (int n = k + 1; n < limit; ++n) {
          den[n] = den[n].add(den[n - k - 1]);
        }
      }
      for (int n = (int) shift; n < limit; ++n) {
        counts[n] = counts[n].add(den[n - (int) shift]);
      }
      // The next summand has one more squared geometric-series factor.
      for (int pass = mDifference == 2 ? 1 : 0; pass < 2; ++pass) {
        for (int n = k + 1; n < limit; ++n) {
          den[n] = den[n].add(den[n - k - 1]);
        }
      }
    }
    mCoefficients = counts;
  }

  @Override
  public Z next() {
    if (++mN == mCoefficients.length) {
      expand(Math.max(16, 2 * mCoefficients.length));
    }
    return mDifference == 0 ? mCoefficients[mN] : mTotal.next().subtract(mCoefficients[mN]);
  }
}
