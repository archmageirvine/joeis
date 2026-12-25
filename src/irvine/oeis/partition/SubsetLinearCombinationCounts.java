package irvine.oeis.partition;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Subset and distinct-partition counts based on linear combinations.
 * @author Gregory Morse
 */
public class SubsetLinearCombinationCounts extends Sequence0 {

  /** Condition imposed on the parts. */
  protected enum Count {
    /** A redundant element in a subset. */
    REDUNDANT,
    /** A redundant element in a subset containing the upper endpoint. */
    REDUNDANT_ENDPOINT,
    /** Largest element is a positive linear combination of all the others. */
    POSITIVE,
    /** Largest element is not such a positive linear combination. */
    NOT_POSITIVE,
    /** Distinct partitions with no such positive combination. */
    STRICT_PARTITION
  }

  private final Count mCount;
  private Z[] mTotals = {};
  private int mN = -1;

  /**
   * Choose the kind of subset or partition count.
   * @param count condition to use
   */
  protected SubsetLinearCombinationCounts(final Count count) {
    mCount = count;
  }

  private static Z extend(final Z bits, final int k, final Z mask, final int limit) {
    Z result = bits;
    for (long step = k; step <= limit; step *= 2) {
      result = result.or(result.shiftLeft(step)).and(mask);
    }
    return result;
  }

  private void irredundant(final int first, final Z bits, final int lower, final int limit, final Z mask) {
    for (int k = first; k <= limit; ++k) {
      if (!bits.testBit(k)) {
        if (k >= lower) {
          mTotals[k] = mTotals[k].add(1);
        }
        if (k < limit) {
          irredundant(k + 1, extend(bits, k, mask, limit), lower, limit, mask);
        }
      }
    }
  }

  private void positive(final int first, final int sum, final Z bits, final int lower, final int limit, final Z mask) {
    final boolean partition = mCount == Count.STRICT_PARTITION;
    final int weight = partition ? limit - sum : limit;
    for (int b = Math.max(first, partition ? lower - sum : lower); b <= weight; ++b) {
      if (bits.testBit(b)) {
        final int index = partition ? b + sum : b;
        mTotals[index] = mTotals[index].add(1);
      }
    }
    for (int k = first; sum + k <= limit && (!partition || sum + 2L * k < limit); ++k) {
      final Z included = extend(bits.shiftLeft(k).and(mask), k, mask, limit);
      positive(k + 1, sum + k, included, lower, limit, mask);
    }
  }

  private void build(final int limit) {
    final int lower = mTotals.length;
    mTotals = Arrays.copyOf(mTotals, limit + 1);
    Arrays.fill(mTotals, lower, mTotals.length, Z.ZERO);
    final Z mask = Z.ONE.shiftLeft(limit + 1L).subtract(1);
    if (mCount == Count.REDUNDANT || mCount == Count.REDUNDANT_ENDPOINT) {
      irredundant(1, Z.ONE, lower, limit, mask);
      if (mCount == Count.REDUNDANT) {
        mTotals[0] = Z.ONE;
      }
    } else {
      positive(1, 0, Z.ONE, lower, limit, mask);
    }
    if (mCount == Count.REDUNDANT || mCount == Count.POSITIVE || mCount == Count.NOT_POSITIVE) {
      for (int k = Math.max(1, lower); k <= limit; ++k) {
        mTotals[k] = mTotals[k].add(mTotals[k - 1]);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mTotals.length) {
      build(mN + 3);
    }
    switch (mCount) {
      case REDUNDANT_ENDPOINT:
        return mN == 0 ? Z.ZERO : Z.ONE.shiftLeft(mN - 1).subtract(mTotals[mN]);
      case REDUNDANT:
      case NOT_POSITIVE:
        return Z.ONE.shiftLeft(mN).subtract(mTotals[mN]);
      case STRICT_PARTITION:
        return Functions.DISTINCT_PARTITIONS.z(mN).subtract(mTotals[mN]);
      default:
        return mTotals[mN];
    }
  }
}
