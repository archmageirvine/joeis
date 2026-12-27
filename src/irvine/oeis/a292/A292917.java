package irvine.oeis.a292;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A292917 Numbers n for which the n-th row of A008284 (partitions of n into k parts) has duplicate values &gt; 1.
 * @author Gregory Morse
 */
public class A292917 extends Sequence1 {

  private final ArrayDeque<Integer> mResults = new ArrayDeque<>();
  private int mN = 0;

  private void search() {
    // Limit the number of rows kept while generating partitions by largest part.
    final int end = mN + Math.min(256, Math.max(1, 1000000 / (mN + 256)));
    final Z[][] rows = new Z[end - mN][];
    for (int n = mN + 1; n <= end; ++n) {
      rows[n - mN - 1] = new Z[n];
    }
    final Z[] counts = new Z[end + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (int k = 1; k <= end; ++k) {
      for (int j = k; j <= end; ++j) {
        counts[j] = counts[j].add(counts[j - k]);
      }
      for (int n = Math.max(k, mN + 1); n <= end; ++n) {
        rows[n - mN - 1][k - 1] = counts[n - k];
      }
    }
    final HashSet<Z> seen = new HashSet<>();
    for (final Z[] row : rows) {
      seen.clear();
      for (final Z t : row) {
        if (!t.isOne() && !seen.add(t)) {
          mResults.add(row.length);
          break;
        }
      }
    }
    mN = end;
  }

  @Override
  public Z next() {
    while (mResults.isEmpty()) {
      search();
    }
    return Z.valueOf(mResults.remove());
  }
}
