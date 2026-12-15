package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Words satisfying a multiset condition on each consecutive block.
 * @author Gregory Morse
 */
public class MultisetWindowSequence extends Sequence1 {

  /** Conditions on the sorted letters in a block. */
  public enum Condition {
    /** Two disjoint pairs have the same sum. */
    PAIRS,
    /** Six letters split into three pairs of equal sum. */
    THREE_PAIRS,
    /** A proper nonempty subset of the specified size has the block average. */
    MEAN,
    /** Equal letters straddle the specified split in sorted order. */
    TIE
  }

  private static boolean subset(final int[] a, final int start, final int size, final int sum) {
    if (size == 0) {
      return sum == 0;
    }
    for (int i = start; i <= a.length - size && a[i] <= sum; ++i) {
      if (subset(a, i + 1, size - 1, sum - a[i])) {
        return true;
      }
    }
    return false;
  }

  private static boolean matches(final int[] a, final Condition condition, final int size) {
    Arrays.sort(a);
    switch (condition) {
      case PAIRS:
        for (int i = 0; i < a.length; ++i) {
          for (int j = i + 1; j < a.length; ++j) {
            for (int k = j + 1; k < a.length; ++k) {
              for (int l = k + 1; l < a.length; ++l) {
                if (a[i] + a[l] == a[j] + a[k]) {
                  return true;
                }
              }
            }
          }
        }
        return false;
      case THREE_PAIRS:
        return a[0] + a[5] == a[1] + a[4] && a[0] + a[5] == a[2] + a[3];
      case MEAN:
        final int target = Arrays.stream(a).sum() * size;
        return target % a.length == 0 && subset(a, 0, size, target / a.length);
      case TIE:
        return a[size - 1] == a[size];
      default:
        throw new IllegalArgumentException();
    }
  }

  private final int[][] mPredecessors;
  private Z[] mCounts;

  /**
   * Construct the sequence, starting with words of one full block.
   * @param alphabet number of letters, starting at zero
   * @param width block length
   * @param condition block condition
   * @param size subset or split size, unused for pairs
   * @param require whether to require rather than forbid a match
   */
  protected MultisetWindowSequence(final int alphabet, final int width, final Condition condition, final int size, final boolean require) {
    final int states = Z.valueOf(alphabet).pow(width - 1).intValueExact();
    mPredecessors = new int[states][];
    mCounts = new Z[states];
    Arrays.fill(mCounts, Z.ONE);
    final int[] block = new int[width];
    final int[] predecessors = new int[alphabet];
    // For a given suffix, prepend each possible letter and drop the last
    // letter to recover the previous suffix.
    for (int s = 0; s < states; ++s) {
      int count = 0;
      for (int x = 0; x < alphabet; ++x) {
        block[0] = x;
        int v = s;
        for (int j = 1; j < width; ++j) {
          block[j] = v % alphabet;
          v /= alphabet;
        }
        if (matches(block, condition, size) == require) {
          predecessors[count++] = (s % (states / alphabet)) * alphabet + x;
        }
      }
      mPredecessors[s] = Arrays.copyOf(predecessors, count);
    }
  }

  @Override
  public Z next() {
    final Z[] counts = new Z[mCounts.length];
    Z total = Z.ZERO;
    for (int s = 0; s < counts.length; ++s) {
      Z sum = Z.ZERO;
      for (final int prev : mPredecessors[s]) {
        sum = sum.add(mCounts[prev]);
      }
      counts[s] = sum;
      total = total.add(sum);
    }
    mCounts = counts;
    return total;
  }
}
