package irvine.oeis.a331;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.PartDivisorPartitions;
import irvine.oeis.Sequence0;

/**
 * A331885 Number of partitions of n into parts having a common factor &gt; 1 with n.
 * @author Gregory Morse
 */
public class A331885 extends Sequence0 {
  private int mN = -1;

  @Override
  public Z next() {
    final Z[] row = new Z[++mN + 1];
    Arrays.fill(row, Z.ZERO);
    row[0] = Z.ONE;
    for (int k = 2; k <= mN; ++k) {
      if (Functions.GCD.i(mN, k) > 1) {
        PartDivisorPartitions.addUnrestricted(row, k);
      }
    }
    return row[mN];
  }
}
