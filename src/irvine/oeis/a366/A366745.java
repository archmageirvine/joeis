package irvine.oeis.a366;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A366745 Triangular array, read by rows: T(n,k) = number of partitions p of n such that d(p, p') = 2k, where p' = contraconjugate of p, and d is the distance function defined in A366156.
 * @author Gregory Morse
 */
public class A366745 extends Triangle {

  private Z[] mCounts;

  /** Construct the sequence. */
  public A366745() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      final List<int[]> parts = new ArrayList<>();
      final IntegerPartition ip = new IntegerPartition(n + 1);
      int[] p;
      while ((p = ip.next()) != null) {
        parts.add(p.clone());
      }
      mCounts = new Z[n + 1];
      Arrays.fill(mCounts, Z.ZERO);
      for (int i = 0; i < parts.size(); ++i) {
        final int[] a = parts.get(i);
        final int[] b = parts.get(parts.size() - 1 - i);
        int dist = 0;
        for (int j = 0; j < a.length; ++j) {
          dist += Math.max(0, a[j] - (j < b.length ? b[j] : 0));
        }
        mCounts[dist] = mCounts[dist].add(1);
      }
    }
    return mCounts[k];
  }
}
