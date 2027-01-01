package irvine.oeis.a238;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A238943 Triangular array read by rows: t(n,k) = size of the Ferrers matrix of p(n,k).
 * @author Gregory Morse
 */
public class A238943 extends Sequence1 {

  private int mN = 1;
  private IntegerPartition mPartitions = new IntegerPartition(mN);

  @Override
  public Z next() {
    int[] p = mPartitions.next();
    if (p == null) {
      mPartitions = new IntegerPartition(++mN);
      p = mPartitions.next();
    }
    return Z.valueOf(Math.max(p.length, p[0]));
  }
}
