package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A125181 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n whose ascent lengths form the k-th partition of the integer n; the partitions of n are ordered in the "Mathematica" ordering.
 * @author Gregory Morse
 */
public class A125181 extends Sequence1 {

  private int mN = 1;
  private IntegerPartition mPartitions = new IntegerPartition(1);

  @Override
  public Z next() {
    int[] p;
    while ((p = mPartitions.next()) == null) {
      mPartitions = new IntegerPartition(++mN);
    }
    Z divisor = Functions.FACTORIAL.z(mN + 1 - p.length);
    int run = 1;
    for (int j = 1; j < p.length; ++j) {
      run = p[j] == p[j - 1] ? run + 1 : 1;
      divisor = divisor.multiply(run);
    }
    return Functions.FACTORIAL.z(mN).divide(divisor);
  }
}
