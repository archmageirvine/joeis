package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.a007.A007305;

/**
 * A335699 Irregular tree read by rows: take the Stern-Brocot tree A007305(n)/A007306(n) and set a(n) = A007306(n) - A007305(n) mod 3.
 * @author Gregory Morse
 */
public class A335699 extends A007305 {

  @Override
  protected Z select(final Z num, final Z den) {
    return den.subtract(num).mod(Z.THREE);
  }
}
