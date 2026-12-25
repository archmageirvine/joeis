package irvine.oeis.recur;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Counts of set partitions with a unique smallest block.
 * @author Gregory Morse
 */
public class UniqueMinimumSetPartitions extends Sequence1 {

  private final boolean mContainsLeast;
  private Z[] mCounts = {Z.ZERO};
  private int mN = 0;

  /**
   * Choose whether the smallest block must contain the least element.
   * @param containsLeast require the smallest block to contain the least element
   */
  protected UniqueMinimumSetPartitions(final boolean containsLeast) {
    mContainsLeast = containsLeast;
  }

  private Z[] counts(final int limit) {
    final Z[] unique = new Z[limit + 1];
    final Z[] larger = new Z[limit + 1];
    final Z[] choose = new Z[limit + 1];
    Arrays.fill(unique, Z.ZERO);
    Arrays.fill(larger, Z.ZERO);
    larger[0] = Z.ONE;
    choose[limit] = Z.ONE;
    for (int k = limit; k > 0; --k) {
      for (int n = k; n <= limit; ++n) {
        if (!larger[n - k].isZero()) {
          final Z ways = mContainsLeast ? choose[n].multiply(k).divide(n) : choose[n];
          unique[n] = unique[n].add(ways.multiply(larger[n - k]));
        }
      }
      // Adjoin any number of indistinguishable blocks of size k.
      // Descending n leaves the old counts intact below the current index.
      if (k > 1) {
        for (int n = limit; n >= k; --n) {
          Z ways = Z.ONE;
          for (int remaining = n, j = 1; remaining >= k; remaining -= k, ++j) {
            ways = ways.multiply(choose[remaining]).divide(j);
            larger[n] = larger[n].add(ways.multiply(larger[remaining - k]));
          }
        }
        for (int n = k; n <= limit; ++n) {
          choose[n] = choose[n].multiply(k).divide(n - k + 1L);
        }
        choose[k - 1] = Z.ONE;
      }
    }
    return unique;
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      mCounts = counts(Math.addExact(mN, Math.min(mN, 128)));
    }
    return mCounts[mN];
  }
}
