package irvine.oeis.a264;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A264395 Number of Mersenne number parts in all partitions of n.
 * @author Gregory Morse
 */
public class A264395 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (long part = 1; part <= mN; part = 2 * part + 1) {
      for (long j = part; j <= mN; j += part) {
        sum = sum.add(Functions.PARTITIONS.z(mN - j));
      }
    }
    return sum;
  }
}
