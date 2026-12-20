package irvine.oeis.a247;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A247205 Numbers k such that 2*k^2 - 1 divides 2^k - 1.
 * @author Georg Fischer
 */
public class A247205 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (!mN.isOne() && !Z.TWO.modPow(mN, mN.square().multiply2().subtract(1)).isOne());
    return mN;
  }
}
