package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.a035.A035497;

/**
 * A154716 Products of three consecutive happy primes A035497.
 * @author Gregory Morse
 */
public class A154716 extends A035497 {

  private Z mA = super.next();
  private Z mB = super.next();

  @Override
  public Z next() {
    final Z c = super.next();
    final Z result = mA.multiply(mB).multiply(c);
    mA = mB;
    mB = c;
    return result;
  }
}
