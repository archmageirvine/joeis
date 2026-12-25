package irvine.oeis.triangle;

import java.util.Map;
import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts Farey gaps less than or equal to their row average.
 * @author Gregory Morse
 */
public class FareyGapComparison extends Sequence0 {
  private final TreeMap<Long, Long> mProducts = new TreeMap<>();
  private final boolean mEqual;
  private long mOrder = -1;
  private long mGaps = 0;
  private long mAbove = 0;

  /**
   * Choose the comparison with the average gap width.
   * @param equal true for equality, false for strict inequality
   */
  protected FareyGapComparison(final boolean equal) {
    mEqual = equal;
  }

  private void update(final long product, final long change) {
    final long next = mProducts.getOrDefault(product, 0L) + change;
    if (next == 0) {
      mProducts.remove(product);
    } else {
      mProducts.put(product, next);
    }
    mAbove += change;
  }

  @Override
  public Z next() {
    if (++mOrder <= 1) {
      mGaps = mOrder;
      return mEqual ? Z.valueOf(mOrder) : Z.ZERO;
    }
    final long previousGaps = mGaps;
    for (long u = 1; u < mOrder; ++u) {
      if (Functions.GCD.l(u, mOrder) == 1) {
        final long parent = u * (mOrder - u);
        if (parent > previousGaps) {
          update(parent, -1);
        }
        final long child = u * mOrder;
        if (child > previousGaps) {
          update(child, 2);
        }
        ++mGaps;
      }
    }
    final long equal = mProducts.getOrDefault(mGaps, 0L);
    while (!mProducts.isEmpty() && mProducts.firstKey() <= mGaps) {
      final Map.Entry<Long, Long> entry = mProducts.pollFirstEntry();
      mAbove -= entry.getValue();
    }
    return Z.valueOf(mEqual ? equal : mAbove);
  }
}
