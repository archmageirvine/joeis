package irvine.oeis.a353;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A353836 Triangle read by rows where T(n,k) is the number of integer partitions of n with k distinct run-sums.
 * @author Gregory Morse
 */
public class A353836 extends Sequence0 {

  private int mN;
  private Z[] mRow = {};
  private int mK;

  static int[] runSums(final int[] p) {
    final int[] sums = new int[p.length];
    int size = 0;
    for (int i = 0; i < p.length; ) {
      final int start = i++;
      while (i < p.length && p[i] == p[start]) {
        ++i;
      }
      sums[size++] = p[start] * (i - start);
    }
    Arrays.sort(sums, 0, size);
    return Arrays.copyOf(sums, size);
  }

  protected int statistic(final int[] p) {
    return (int) Arrays.stream(runSums(p)).distinct().count();
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = new Z[mN + 1];
      Arrays.fill(mRow, Z.ZERO);
      final IntegerPartition partitions = new IntegerPartition(mN++);
      int[] p;
      while ((p = partitions.next()) != null) {
        final int k = statistic(p);
        mRow[k] = mRow[k].add(1);
      }
      mK = 0;
    }
    return mRow[mK++];
  }
}
