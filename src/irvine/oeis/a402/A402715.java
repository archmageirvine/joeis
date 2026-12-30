package irvine.oeis.a402;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402715 Number of partitions of n into parts having distinct numbers of positive divisors.
 * @author Gregory Morse
 */
public class A402715 extends Sequence0 {

  private Z[] mCounts = {Z.ONE};
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      mCounts = new Z[2 * mN];
      Arrays.fill(mCounts, Z.ZERO);
      mCounts[0] = Z.ONE;
      final Map<Integer, List<Integer>> groups = new TreeMap<>();
      for (int k = 1; k < mCounts.length; ++k) {
        groups.computeIfAbsent(Functions.SIGMA0.i(k), key -> new ArrayList<>()).add(k);
      }
      // Choose at most one part from each divisor-count class.
      for (final List<Integer> parts : groups.values()) {
        for (int j = mCounts.length - 1; j > 0; --j) {
          for (final int part : parts) {
            if (part > j) {
              break;
            }
            mCounts[j] = mCounts[j].add(mCounts[j - part]);
          }
        }
      }
    }
    return mCounts[mN];
  }
}
