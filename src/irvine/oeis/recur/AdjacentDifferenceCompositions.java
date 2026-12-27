package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts compositions with restricted differences between neighboring parts.
 * @author Gregory Morse
 */
public class AdjacentDifferenceCompositions extends Sequence0 {

  private final class Counts {
    private final int mDifference;
    private final List<Z[]> mEnding = new ArrayList<>();
    private final List<Z> mTotals = new ArrayList<>();

    Counts(final int difference) {
      mDifference = difference;
      mEnding.add(new Z[1]);
      mTotals.add(Z.ONE);
    }

    private boolean allows(final int distance) {
      return (mBounded ? distance <= mDifference && distance != 0 : distance == mDifference)
        || mEqual && distance == 0;
    }

    private Z ending(final int sum, final int last) {
      if (last < 1 || last > sum) {
        return Z.ZERO;
      }
      if (last == sum) {
        return Z.ONE;
      }
      final Z[] counts = mEnding.get(sum);
      if (last < counts.length) {
        return counts[last];
      }
      // Larger last parts cannot occur in a composition with three or more parts.
      return allows(Math.abs(sum - 2 * last)) ? Z.ONE : Z.ZERO;
    }

    Z count(final int n) {
      while (mTotals.size() <= n) {
        final int sum = mTotals.size();
        final int max = Math.min(sum - 1, (sum + mDifference) / 2);
        final int cached = Math.min(max, sum / 3 + mDifference);
        final Z[] counts = new Z[cached + 1];
        Z total = Z.ONE;
        for (int last = 1; last <= max; ++last) {
          final int rest = sum - last;
          Z c = Z.ZERO;
          if (last > cached) {
            if (allows(Math.abs(rest - last))) {
              c = Z.ONE;
            }
          } else if (mBounded) {
            for (int previous = Math.max(1, last - mDifference); previous <= Math.min(rest, last + mDifference); ++previous) {
              if (mEqual || previous != last) {
                c = c.add(ending(rest, previous));
              }
            }
          } else {
            c = c.add(ending(rest, last - mDifference));
            if (mDifference != 0) {
              c = c.add(ending(rest, last + mDifference));
              if (mEqual) {
                c = c.add(ending(rest, last));
              }
            }
          }
          if (last <= cached) {
            counts[last] = c;
          }
          total = total.add(c);
        }
        mEnding.add(counts);
        mTotals.add(total);
      }
      return mTotals.get(n);
    }
  }

  private final boolean mBounded;
  private final boolean mEqual;
  private final int mFixedDifference;
  private final Map<Integer, Counts> mCounts = new HashMap<>();
  private int mN = 0;
  private int mDifference = 0;

  /**
   * Choose the allowed differences.
   * @param difference maximum absolute difference, or -1 to read by antidiagonals
   * @param bounded true to allow positive differences below the bound
   * @param equal true to allow equal neighbors
   */
  protected AdjacentDifferenceCompositions(final int difference, final boolean bounded, final boolean equal) {
    mFixedDifference = difference;
    mBounded = bounded;
    mEqual = equal;
  }

  @Override
  public Z next() {
    if (mFixedDifference >= 0) {
      return mCounts.computeIfAbsent(mFixedDifference, Counts::new).count(mN++);
    }
    final Z count = mCounts.computeIfAbsent(mDifference, Counts::new).count(mN);
    if (mDifference == 0) {
      mDifference = mN + 1;
      mN = 0;
    } else {
      --mDifference;
      ++mN;
    }
    return count;
  }
}
