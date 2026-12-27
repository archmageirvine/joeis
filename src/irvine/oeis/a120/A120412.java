package irvine.oeis.a120;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a199.A199840;

/**
 * A120412 Number of unlabeled graphs with n equal to the number of vertices plus the number of edges.
 * @author Gregory Morse
 */
public class A120412 extends Sequence1 {

  private final Map<Integer, Z[]> mRows = new HashMap<>();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ONE; // Edgeless graph
    for (int e = 1; e < mN; ++e) {
      // At most 2e vertices are nonisolated.
      final int v = Math.min(mN - e, 2 * e);
      if (e > (long) v * (v - 1) / 2) {
        break;
      }
      final int k = Math.min(e, v * (v - 1) / 2 - e);
      Z[] row = mRows.get(v);
      if (row == null || k >= row.length) {
        row = A199840.counts(v, 2 * k, false);
        mRows.put(v, row);
      }
      sum = sum.add(row[k]);
    }
    return sum;
  }
}
