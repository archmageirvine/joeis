package irvine.oeis.a325;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A325414 Irregular triangle read by rows where T(n,k) is the number of integer partitions of n with omega-sequence summing to k.
 * @author Gregory Morse
 */
public class A325414 extends Sequence0 {

  private final List<Z> mRow = new ArrayList<>();
  private int mN = -1;
  private int mK = 0;

  private int weight(final int[] part) {
    int[] p = part;
    int sum = p.length;
    final int[] counts = new int[mN + 1];
    while (p.length > 1) {
      IntegerPartition.toCountForm(p, counts);
      p = Arrays.stream(counts).filter(v -> v != 0).toArray();
      sum += p.length;
    }
    return sum;
  }

  @Override
  public Z next() {
    if (mK == mRow.size()) {
      mRow.clear();
      mK = 0;
      final IntegerPartition partitions = new IntegerPartition(++mN);
      int[] p;
      while ((p = partitions.next()) != null) {
        final int k = weight(p);
        while (mRow.size() <= k) {
          mRow.add(Z.ZERO);
        }
        mRow.set(k, mRow.get(k).add(1));
      }
    }
    return mRow.get(mK++);
  }
}
