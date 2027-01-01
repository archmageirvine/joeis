package irvine.oeis.a365;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A365925 Number of subset-sums of strict integer partitions of n.
 * @author Gregory Morse
 */
public class A365925 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    return DistinctPartsPartition.iterate(mN, Z.ZERO, (sum, p) -> {
      Z bits = Z.ONE;
      for (final int part : p) {
        bits = bits.or(bits.shiftLeft(part));
      }
      return sum.add(bits.bitCount());
    });
  }
}
