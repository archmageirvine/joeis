package irvine.oeis.a376;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A376379 Heinz numbers of integer partitions (x_1, ..., x_k) with at least 2 parts, sorted by increasing multinomial coefficients (x_1 + ... + x_k)!/(x_1! * ... * x_k!). In case of ties, the partitions are sorted in standard order as in A080577.
 * @author Gregory Morse
 */
public class A376379 extends Sequence1 {

  private long mLimit = 1;
  private long mN = 1;
  private final TreeMap<Long, List<int[]>> mRows = new TreeMap<>();
  private final Queue<Z> mPending = new ArrayDeque<>();

  private static int compare(final int[] a, final int[] b) {
    final int c = Integer.compare(Arrays.stream(a).sum(), Arrays.stream(b).sum());
    if (c != 0) {
      return c;
    }
    for (int i = 1; i <= Math.min(a.length, b.length); ++i) {
      final int d = Integer.compare(b[b.length - i], a[a.length - i]);
      if (d != 0) {
        return d;
      }
    }
    return 0;
  }

  @Override
  public Z next() {
    if (mPending.isEmpty()) {
      if (++mN > mLimit) {
        mLimit = Math.multiplyExact(mLimit, 2);
        A376372.fill(mRows, mLimit);
      }
      final List<int[]> rows = mRows.remove(mN);
      if (rows != null) {
        rows.sort(A376379::compare);
        for (final int[] parts : rows) {
          Z heinz = Z.ONE;
          for (final int k : parts) {
            heinz = heinz.multiply(Functions.PRIME.z(k));
          }
          mPending.add(heinz);
        }
      }
      mPending.add(Functions.PRIME.z(mN - 1).multiply2());
    }
    return mPending.remove();
  }
}
