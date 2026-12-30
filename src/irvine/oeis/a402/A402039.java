package irvine.oeis.a402;

import java.util.BitSet;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402039 Number of compositions of n containing all of their distinct multiplicities.
 * @author Gregory Morse
 */
public class A402039 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final IntegerPartition partitions = new IntegerPartition(++mN);
    final BitSet parts = new BitSet();
    final BitSet counts = new BitSet();
    Z sum = Z.ZERO;
    int[] p;
    while ((p = partitions.next()) != null) {
      parts.clear();
      counts.clear();
      for (int i = 0; i < p.length; ) {
        final int start = i;
        final int d = p[i++];
        parts.set(d);
        while (i < p.length && p[i] == d) {
          ++i;
        }
        counts.set(i - start);
      }
      counts.andNot(parts);
      if (counts.isEmpty()) {
        sum = sum.add(IntegerPartition.multiplicity(p));
      }
    }
    return sum;
  }
}
