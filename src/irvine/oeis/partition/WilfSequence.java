package irvine.oeis.partition;

import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Partitions or compositions with distinct multiplicities and a prescribed
 * number of parts (counted with or without repetition).
 * @author Gregory Morse
 */
public class WilfSequence extends AbstractSequence {

  private final int mParts;
  private final boolean mDistinct;
  private final boolean mOrdered;
  private int mN;
  private Z[] mCounts = new Z[0];

  /**
   * Construct the sequence.
   * @param offset first index
   * @param parts required number of parts
   * @param distinct count distinct parts rather than all parts
   * @param ordered count compositions rather than partitions
   */
  protected WilfSequence(final int offset, final int parts, final boolean distinct, final boolean ordered) {
    super(offset);
    mN = offset;
    mParts = parts;
    mDistinct = distinct;
    mOrdered = ordered;
  }

  private final class Counter {
    private final HashMap<BitSet, Z[]> mCache = new HashMap<>();
    private final BitSet mSet = new BitSet();
    private final int mLimit;
    private final int mSlack;

    private Counter(final int limit) {
      mLimit = limit;
      mSlack = limit - getOffset();
    }

    // Least weight: pair the largest multiplicity with part 1, the next with part 2, etc.
    private int minimum() {
      int weight = 0;
      int part = 0;
      for (int k = mSet.length() - 1; k > 0; k = mSet.previousSetBit(k - 1)) {
        weight += ++part * k;
      }
      return weight;
    }

    // Subtract one from every part until the smallest vanishes. For a set S
    // of multiplicities this gives G(S) = x^sum(S) / (1-x^sum(S)) * sum G(S - {k}).
    // Store coefficients relative to the least weight of S.
    private Z[] coefficients(final int sum, final int min, final int slack) {
      final Z[] known = mCache.get(mSet);
      if (known != null) {
        return known;
      }
      final Z[] row = new Z[slack + 1];
      Arrays.fill(row, Z.ZERO);
      if (sum == 0) {
        row[0] = Z.ONE;
      } else {
        for (int k = mSet.nextSetBit(1); k >= 0; k = mSet.nextSetBit(k + 1)) {
          mSet.clear(k);
          final int base = minimum();
          final int shift = sum + base - min;
          if (shift <= slack) {
            final Z[] prev = coefficients(sum - k, base, mSlack);
            for (int j = shift; j <= slack; ++j) {
              row[j] = row[j].add(prev[j - shift]);
            }
          }
          mSet.set(k);
        }
        for (int j = sum; j <= slack; ++j) {
          row[j] = row[j].add(row[j - sum]);
        }
      }
      if (slack == mSlack) {
        mCache.put((BitSet) mSet.clone(), row);
      }
      return row;
    }

    private void count(final int next, final int remaining, final int sum, final Z weight) {
      if (remaining == 0) {
        final int min = minimum();
        final Z[] row = coefficients(sum, min, mLimit - min);
        for (int j = Math.max(0, mN - min); j < row.length; ++j) {
          final int n = min + j;
          mCounts[n] = mCounts[n].add(row[j].multiply(weight));
        }
        return;
      }
      for (int k = next; mDistinct || k <= remaining; ++k) {
        mSet.set(k);
        final int r = mDistinct ? remaining - 1 : 0;
        // The cheapest completion uses k+1,...,k+r as remaining multiplicities.
        final int bound = minimum() + r * (sum + k) + k * r * (r + 1) / 2 + r * (r + 1) * (r + 2) / 6;
        if (bound > mLimit) {
          mSet.clear(k);
          break;
        }
        count(k + 1, remaining - (mDistinct ? 1 : k), sum + k, mOrdered ? weight.multiply(Binomial.binomial(sum + k, k)) : weight);
        mSet.clear(k);
      }
    }
  }

  @Override
  public Z next() {
    if (mN >= mCounts.length) {
      final int limit = mN + (mDistinct ? 7 : 63);
      mCounts = new Z[limit + 1];
      Arrays.fill(mCounts, Z.ZERO);
      new Counter(limit).count(1, mParts, 0, Z.ONE);
    }
    return mCounts[mN++];
  }
}
