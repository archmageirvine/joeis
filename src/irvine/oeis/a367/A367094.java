package irvine.oeis.a367;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.TreeMap;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A367094 Irregular triangle read by rows with trailing zeros removed where T(n,k) is the number of integer partitions of 2n whose number of submultisets summing to n is k.
 * @author Gregory Morse
 */
public class A367094 extends Sequence0 {

  private final Queue<Z> mRow = new ArrayDeque<>();
  private int mN = -1;

  private int ways(final int[] p) {
    final int[] c = new int[mN + 1];
    c[0] = 1;
    for (int i = 0; i < p.length; ) {
      final int start = i;
      final int part = p[i++];
      while (i < p.length && p[i] == part) {
        ++i;
      }
      for (int j = mN; j >= part; --j) {
        for (int k = 1; k <= i - start && k * part <= j; ++k) {
          c[j] = Math.addExact(c[j], c[j - k * part]);
        }
      }
    }
    return c[mN];
  }

  @Override
  public Z next() {
    if (mRow.isEmpty()) {
      final TreeMap<Integer, Z> counts = new TreeMap<>();
      final IntegerPartition ip = new IntegerPartition(2 * ++mN);
      int[] p;
      while ((p = ip.next()) != null) {
        counts.merge(ways(p), Z.ONE, Z::add);
      }
      for (int k = 0; k <= counts.lastKey(); ++k) {
        mRow.add(counts.getOrDefault(k, Z.ZERO));
      }
    }
    return mRow.remove();
  }
}
