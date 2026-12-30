package irvine.oeis.a096;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.MultisetPartitions;
import irvine.oeis.Sequence0;

/**
 * A096443 Number of partitions of a multiset whose signature is the n-th partition (in Mathematica order).
 * @author Gregory Morse
 */
public class A096443 extends Sequence0 {

  private int mN = 0;
  private IntegerPartition mPartitions = new IntegerPartition(0);

  @Override
  public Z next() {
    int[] p = mPartitions.next();
    if (p == null) {
      mPartitions = new IntegerPartition(++mN);
      p = mPartitions.next();
    }
    return MultisetPartitions.unrestricted(p);
  }
}
