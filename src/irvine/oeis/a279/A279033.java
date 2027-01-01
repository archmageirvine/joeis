package irvine.oeis.a279;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.TreeMap;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A279033 Irregular triangular array: T(n,i) = number of strict partitions of n having crossover index k; see Comments.
 * @author Gregory Morse
 */
public class A279033 extends Sequence1 {

  private final Queue<Z> mRow = new ArrayDeque<>();
  private int mN = 0;

  @Override
  public Z next() {
    if (mRow.isEmpty()) {
      final TreeMap<Integer, Z> counts = new TreeMap<>();
      final DistinctPartsPartition ip = new DistinctPartsPartition(++mN);
      int[] p;
      while ((p = ip.next()) != null) {
        int sum = 0;
        int k = 0;
        while (sum < (mN + 1L) / 2) {
          sum += p[k++];
        }
        counts.merge(k, Z.ONE, Z::add);
      }
      mRow.addAll(counts.values());
    }
    return mRow.remove();
  }
}
