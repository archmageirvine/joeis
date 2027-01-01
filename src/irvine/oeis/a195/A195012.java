package irvine.oeis.a195;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A195012 Sum of positive cranks minus the sum of positive ranks of all partitions of n.
 * @author Gregory Morse
 */
public class A195012 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    return IntegerPartition.iterate(mN, Z.ZERO, (sum, p) -> sum.add(Math.max(0, IntegerPartition.crank(p)) - Math.max(0, p[0] - p.length)));
  }
}
