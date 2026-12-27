package irvine.oeis.a284;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A284593 Square array read by antidiagonals: T(n,k) = the number of pairs of partitions of n and k respectively, such that each partition is composed of distinct parts and the pair of partitions have no part in common.
 * @author Gregory Morse
 */
public class A284593 extends Triangle {

  private Z[][] mCounts = {};

  @Override
  protected Z compute(final int n, final int k) {
    if (n >= mCounts.length) {
      final int size = 2 * n + 1;
      mCounts = new Z[size][];
      for (int i = 0; i < size; ++i) {
        mCounts[i] = new Z[i + 1];
        Arrays.fill(mCounts[i], Z.ZERO);
      }
      mCounts[0][0] = Z.ONE;
      // Each part either is omitted or belongs to exactly one partition.
      for (int j = 1; j < size; ++j) {
        for (int r = size - 1; r >= j; --r) {
          for (int i = 0; i <= r - j; ++i) {
            final Z v = mCounts[r - j][i];
            mCounts[r][i] = mCounts[r][i].add(v);
            mCounts[r][i + j] = mCounts[r][i + j].add(v);
          }
        }
      }
    }
    return mCounts[n][k];
  }
}
