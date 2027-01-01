package irvine.oeis.a326;

import irvine.math.partition.FixedLengthPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A326641 Number of integer partitions of n whose mean and geometric mean are both integers.
 * @author Gregory Morse
 */
public class A326641 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z count = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      if (mN % k == 0) {
        final FixedLengthPartition ip = new FixedLengthPartition(mN, k);
        int[] p;
        while ((p = ip.next()) != null) {
          Z product = Z.ONE;
          for (final int part : p) {
            product = product.multiply(part);
          }
          if (product.root(k).pow(k).equals(product)) {
            count = count.add(1);
          }
        }
      }
    }
    return count;
  }
}
