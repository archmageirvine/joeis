package irvine.oeis.a135;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A135354 a(0)=1, a(n) = largest divisor of n! that is coprime to a(n-1).
 * @author Gregory Morse
 */
public class A135354 extends Sequence0 {

  private long mN = -1;
  private Z mF = Z.ONE;
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    if (++mN > 0) {
      mF = mF.multiply(mN);
      Z t = mF;
      for (Z g = t.gcd(mA); !Z.ONE.equals(g); g = t.gcd(mA)) {
        t = t.divide(g);
      }
      mA = t;
    }
    return mA;
  }
}
