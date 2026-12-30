package irvine.oeis.a403;

import java.util.BitSet;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403228 Number of compositions of 2*n whose sum of distinct multiplicities is n.
 * @author Gregory Morse
 */
public class A403228 extends Sequence0 {

  private int mN = -1;

  static int sumOfDistinctMultiplicities(final int[] p, final BitSet seen) {
    seen.clear();
    int sum = 0;
    for (int i = 0; i < p.length; ) {
      final int start = i;
      final int d = p[i++];
      while (i < p.length && p[i] == d) {
        ++i;
      }
      if (!seen.get(i - start)) {
        seen.set(i - start);
        sum += i - start;
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    final IntegerPartition partitions = new IntegerPartition(2 * ++mN);
    final BitSet seen = new BitSet();
    Z sum = Z.ZERO;
    int[] p;
    while ((p = partitions.next()) != null) {
      if (sumOfDistinctMultiplicities(p, seen) == mN) {
        sum = sum.add(IntegerPartition.multiplicity(p));
      }
    }
    return sum;
  }
}
