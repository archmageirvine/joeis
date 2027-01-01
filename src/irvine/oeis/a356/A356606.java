package irvine.oeis.a356;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A356606 Number of strict integer partitions of n where all parts have neighbors.
 * @author Gregory Morse
 */
public class A356606 extends Sequence0 {

  private int mN = -1;
  private Z[] mCounts = new Z[0];

  private static Z[] zeros(final int size) {
    final Z[] counts = new Z[size];
    Arrays.fill(counts, Z.ZERO);
    return counts;
  }

  private void expand(final int size) {
    final Z[] absent = zeros(size);
    final Z[] single = zeros(size);
    final Z[] joined = zeros(size);
    absent[0] = Z.ONE;
    // At each part k, either omit it, start a new run, or extend
    // the previous run. A singleton cannot be followed by a gap.
    for (int k = 1; k < size; ++k) {
      for (int j = size - 1; j >= k; --j) {
        absent[j] = absent[j].add(joined[j]);
        joined[j] = single[j - k].add(joined[j - k]);
        single[j] = absent[j - k];
      }
      single[k - 1] = Z.ZERO;
    }
    mCounts = absent;
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      expand(Math.addExact(mN, Math.max(32, mN / 3)));
    }
    return mCounts[mN];
  }
}
