package irvine.oeis.a298;

import irvine.math.z.Z;
import irvine.oeis.a000.A000275;

/**
 * A298595 G.f.: Sum_{n&gt;=0} a(n)*x^(2*n)/((2*n)!)^2 = 1/BesselJ(0,x).
 * @author Gregory Morse
 */
public class A298595 extends A000275 {

  private Z mOddFactorial = Z.ONE;

  @Override
  public Z next() {
    final Z term = super.next();
    if (mN > 0) {
      mOddFactorial = mOddFactorial.multiply(2L * mN - 1);
    }
    return term.multiply(mOddFactorial.square());
  }
}
