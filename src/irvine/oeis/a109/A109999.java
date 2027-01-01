package irvine.oeis.a109;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A109999 Integer part of Lorentz gamma factor = 1/sqrt(1 - (beta)^2) for beta = 0.9999...(with 9 appearing n times) = 1 - 10^(-n).
 * @author Gregory Morse
 */
public class A109999 extends Sequence1 {

  private Z mPower = Z.ONE;

  @Override
  public Z next() {
    mPower = mPower.multiply(10);
    return mPower.square().divide(mPower.multiply2().subtract(1)).sqrt();
  }
}
