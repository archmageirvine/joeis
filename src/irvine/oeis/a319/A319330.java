package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.math.partition.FixedLengthPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A319330 Number of integer partitions of n whose length is equal to the GCD of the parts and whose sum is equal to the LCM of the parts.
 * @author Gregory Morse
 */
public class A319330 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z count = Z.ZERO;
    // Divide all parts by their gcd, which is also the length.
    for (int k = 1; k <= mN / k; ++k) {
      if (mN % k == 0) {
        final int sum = mN / k;
        final FixedLengthPartition ip = new FixedLengthPartition(sum, k);
        int[] p;
        while ((p = ip.next()) != null) {
          int gcd = 0;
          int lcm = 1;
          for (final int v : p) {
            if (sum % v != 0) {
              lcm = 0;
              break;
            }
            gcd = Functions.GCD.i(gcd, v);
            lcm = Functions.LCM.i(lcm, v);
          }
          if (gcd == 1 && lcm == sum) {
            count = count.add(1);
          }
        }
      }
    }
    return count;
  }
}
