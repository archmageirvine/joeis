package irvine.oeis;

import java.util.function.IntToLongFunction;

import irvine.util.array.DynamicLongArray;
import irvine.util.string.English;

/**
 * Counting steps in a Josephus process that skips the letters of successive US English numbers.
 * @author Gregory Morse
 */
public class SpellingJosephus implements IntToLongFunction {

  private final DynamicLongArray mSteps = new DynamicLongArray();
  private final boolean mDealFirst;

  /**
   * Construct the schedule.
   * @param dealFirst whether to remove the first person before spelling one
   */
  public SpellingJosephus(final boolean dealFirst) {
    mDealFirst = dealFirst;
    mSteps.set(0, 0);
  }

  private void extend(final int j) {
    for (int i = mSteps.length(); i <= j; ++i) {
      final int k = mDealFirst ? i - 1 : i;
      final long step = k == 0 ? 1 : 1L + English.SINGLETON.toRawText(k).length();
      mSteps.set(i, mSteps.get(i - 1) + step);
    }
  }

  @Override
  public long applyAsLong(final int j) {
    extend(j);
    return mSteps.get(j) - mSteps.get(j - 1);
  }

  /**
   * Test the survivor by tracking one position rather than recomputing the full order.
   * @param n number of people
   * @param position zero-based initial position
   * @return whether the indicated person is the survivor
   */
  public boolean survives(final int n, final int position) {
    extend(n - 1);
    int j = 0;
    long r = position;
    while (j < n - 1) {
      final long limit = mSteps.get(j) + r;
      // Skip all eliminations wholly before this person's position.
      int lo = j;
      int hi = n;
      while (hi - lo > 1) {
        final int mid = lo + (hi - lo) / 2;
        if (mSteps.get(mid) <= limit) {
          lo = mid;
        } else {
          hi = mid;
        }
      }
      r = limit - mSteps.get(lo);
      j = lo;
      if (j < n - 1) {
        final int size = n - j;
        final long victim = (mSteps.get(j + 1) - mSteps.get(j) - 1) % size;
        if (r == victim) {
          return false;
        }
        r = Math.floorMod(r - victim - 1, size);
        ++j;
      }
    }
    return true;
  }
}
