package irvine.oeis.a342;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A342515 Number of strict partitions of n with constant (equal) first-quotients.
 * @author Gregory Morse
 */
public class A342515 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    return DistinctPartsPartition.count(mN, p -> {
      for (int i = 2; i < p.length; ++i) {
        if ((long) p[i] * p[i - 2] != (long) p[i - 1] * p[i - 1]) {
          return false;
        }
      }
      return true;
    });
  }
}
