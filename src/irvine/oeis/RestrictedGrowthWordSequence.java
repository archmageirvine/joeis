package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts restricted-growth words by their length and local run conditions.
 * @author Gregory Morse
 */
public class RestrictedGrowthWordSequence extends Sequence1 {

  /** Conditions on maximal runs or consecutive triples. */
  public enum Rule {
    /** Unrestricted words with at least k letters. */
    UNRESTRICTED,
    /** Every maximal run has length at least k. */
    MINIMUM_RUN,
    /** At least k+2 letters, with no three consecutive equal letters. */
    NO_EQUAL_TRIPLE,
    /** At least k+2 letters, with no three consecutive distinct letters. */
    NO_DISTINCT_TRIPLE
  }

  private final Rule mRule;
  private final int mColumn;
  private int mN = 0;
  private int mK = 0;
  private int mDiagonal = 0;
  private Z[] mSingle = {Z.ZERO, Z.ONE};
  private Z[] mOther = {Z.ZERO, Z.ZERO};
  private final List<Z[]> mTails = new ArrayList<>();

  /**
   * Construct a fixed column or the full antidiagonal table.
   * @param rule local condition
   * @param column fixed positive column, or zero to read by antidiagonals
   */
  public RestrictedGrowthWordSequence(final Rule rule, final int column) {
    mRule = rule;
    mColumn = column;
    mTails.add(new Z[] {Z.ONE});
    mTails.add(new Z[] {Z.ONE, Z.ONE});
  }

  private static Z unrestricted(final int length, final int minimum) {
    Z total = Z.ZERO;
    for (int k = minimum; k <= length; ++k) {
      total = total.add(Functions.STIRLING2.z(length, k));
    }
    return total;
  }

  private static Z minimumRun(final int length, final int minimum) {
    Z total = Z.ZERO;
    for (int runs = 1; runs <= length / minimum; ++runs) {
      // Collapse each run. Partitions of a path into independent sets are
      // counted by Bell(runs - 1), from its chromatic polynomial q(q-1)^(runs-1).
      total = total.add(Binomial.binomial(length - (long) (minimum - 1) * runs - 1, runs - 1)
        .multiply(Functions.BELL.z(runs - 1)));
    }
    return total;
  }

  private Z noTriple(final int length, final int minimum) {
    while (mTails.size() <= length) {
      final int n = mTails.size();
      final Z[] single = new Z[n + 1];
      final Z[] other = new Z[n + 1];
      Arrays.fill(single, Z.ZERO);
      Arrays.fill(other, Z.ZERO);
      for (int k = 1; k < n; ++k) {
        final Z s = mSingle[k];
        final Z d = mOther[k];
        if (mRule == Rule.NO_EQUAL_TRIPLE) {
          // A different letter starts a singleton; only a singleton can repeat.
          single[k] = single[k].add(s.add(d).multiply(k - 1));
          single[k + 1] = s.add(d);
          other[k] = s;
        } else {
          // A distinct final pair can only be followed by one of its members.
          single[k] = s.add(d);
          other[k] = other[k].add(s.multiply(k - 1).add(d));
          other[k + 1] = s;
        }
      }
      final Z[] tails = new Z[n + 1];
      Z total = Z.ZERO;
      for (int k = n; k >= 0; --k) {
        total = total.add(single[k]).add(other[k]);
        tails[k] = total;
      }
      mTails.add(tails);
      mSingle = single;
      mOther = other;
    }
    return minimum > length ? Z.ZERO : mTails.get(length)[minimum];
  }

  @Override
  public Z next() {
    if (mColumn != 0) {
      ++mN;
      mK = mColumn;
    } else if (mK <= 1) {
      mN = 1;
      mK = ++mDiagonal;
    } else {
      --mK;
      ++mN;
    }
    switch (mRule) {
      case UNRESTRICTED:
        return unrestricted(mN + mK - 1, mK);
      case MINIMUM_RUN:
        return minimumRun(mN + 2 * mK - 2, mK);
      case NO_EQUAL_TRIPLE:
        return noTriple(mN + mK + 1, mK + 2);
      default:
        return noTriple(mN + 2 * mK + 1, mK + 2);
    }
  }
}
