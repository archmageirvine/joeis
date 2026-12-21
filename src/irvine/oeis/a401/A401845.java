package irvine.oeis.a401;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A401845 Triangle read by rows: T(n,k) is the number of permutations in S_n whose order is divisible by k, for 1 &lt;= k &lt;= n.
 * @author Sean A. Irvine
 */
public class A401845 extends Sequence1 {

  private int mN = 0;
  private int mM = 0;
  private Z[] mRow = null;

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 1;
      mRow = new Z[mN + 1];
      Arrays.fill(mRow, Z.ZERO);
      final IntegerPartition part = new IntegerPartition(mN);
      int[] p;
      final int[] c = new int[mN + 1];
      while ((p = part.next()) != null) {
        IntegerPartition.toCountForm(p, c);
        final Z v = Functions.FACTORIAL.z(mN).divide(PartitionUtils.per(c));
        final int lcm = Functions.LCM.i(p);
        for (int k = 1; k <= Math.min(lcm, mN); ++k) {
          if (lcm % k == 0) {
            mRow[k] = mRow[k].add(v);
          }
        }
      }
    }
    return mRow[mM];
  }
}
