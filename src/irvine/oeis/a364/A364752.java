package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A364752 Number of subsets of {1..n} containing n and all first differences.
 * @author Gregory Morse
 */
public class A364752 extends Sequence0 {

  private int mN = -1;

  // Append an element by adding a gap already in the subset. Once
  // the largest element reaches the midpoint, no further element can
  // be a gap, so the remaining distance is an ordinary composition.
  private Z count(final int[] set, final int size) {
    final int last = set[size - 1];
    final int left = mN - last;
    if (left <= last) {
      final Z[] ways = new Z[left + 1];
      ways[0] = Z.ONE;
      for (int k = 1; k <= left; ++k) {
        Z sum = Z.ZERO;
        for (int j = 0; j < size && set[j] <= k; ++j) {
          sum = sum.add(ways[k - set[j]]);
        }
        ways[k] = sum;
      }
      return ways[left];
    }
    Z sum = Z.ZERO;
    for (int j = 0; j < size; ++j) {
      set[size] = last + set[j];
      sum = sum.add(count(set, size + 1));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final int[] set = new int[mN];
    Z sum = Z.ONE; // Singleton
    for (int k = 1; k <= mN / 2; ++k) {
      set[0] = k;
      sum = sum.add(count(set, 1));
    }
    return sum;
  }
}
