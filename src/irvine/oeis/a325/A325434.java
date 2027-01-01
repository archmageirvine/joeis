package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A325434 Row sums of A325433.
 * @author Gregory Morse
 */
public class A325434 extends Sequence1 {

  private int mN;

  @Override
  public Z next() {
    ++mN;
    // In the alternating row sum for A325433 only j of parity n-1 survive.
    Z sum = Z.ZERO;
    for (long j = (mN - 1) & 1; j * (3 * j + 1) <= 2L * mN; j += 2) {
      final long k = mN - j * (3 * j + 1) / 2;
      sum = sum.add(Functions.PARTITIONS.z(k)).subtract(Functions.PARTITIONS.z(k - 2 * j - 1));
    }
    return sum;
  }
}
