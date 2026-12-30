package irvine.oeis.a186;

import irvine.math.z.Z;
import irvine.oeis.a064.A064413;

/**
 * A186118 EKG sequence A064413 without triples of successive 2*prime(k), prime(k), 3*prime(k).
 * @author Gregory Morse
 */
public class A186118 extends A064413 {

  private Z mA;
  private Z mB;

  @Override
  public Z next() {
    while (true) {
      if (mA == null) {
        mA = super.next();
        mB = super.next();
      }
      final Z c = super.next();
      if (mA.equals(mB.multiply2()) && c.equals(mB.multiply(3)) && mB.isProbablePrime()) {
        mA = null;
      } else {
        final Z res = mA;
        mA = mB;
        mB = c;
        return res;
      }
    }
  }
}
