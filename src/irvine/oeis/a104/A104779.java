package irvine.oeis.a104;

import irvine.math.partition.IntegerPartition;
import irvine.math.partition.Kostka;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A104779 a(n) is the sum of entries of n-th Kostka matrix for the partitions of n.
 * @author Gregory Morse
 */
public class A104779 extends Sequence0 {

  private final Kostka mKostka = new Kostka();
  private int mN = -1;

  @Override
  public Z next() {
    final IntegerPartition ip = new IntegerPartition(++mN);
    Z sum = Z.ZERO;
    int[] p;
    while ((p = ip.next()) != null) {
      sum = sum.add(mKostka.columnSum(p));
    }
    return sum;
  }
}
