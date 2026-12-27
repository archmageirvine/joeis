package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A175312 Maximum value on Lower Shuffle Part of Kimberling's Expulsion Array (A035486).
 * @author Gregory Morse
 */
public class A175312 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    final Z u = mN.add(2);
    final int lambda = u.divide(3).bitLength() - 1;
    return mN.subtract(lambda).multiply(3).add(1).subtract(u.shiftRight(lambda));
  }
}
