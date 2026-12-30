package irvine.oeis.a240;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A240400 Numbers n having a partition into distinct parts of form 3^k-2^k.
 * @author Gregory Morse
 */
public class A240400 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    // The weights are superincreasing, so the binary masks give sums in order.
    Z sum = Z.ZERO;
    for (long k = mN++; k != 0; k &= k - 1) {
      final int j = Long.numberOfTrailingZeros(k) + 1;
      sum = sum.add(Z.THREE.pow(j).subtract(Z.ONE.shiftLeft(j)));
    }
    return sum;
  }
}
