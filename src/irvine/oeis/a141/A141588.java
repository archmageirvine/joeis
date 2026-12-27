package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.a120.A120082;

/**
 * A141588 Numerators of expansion for Debye function (D(1,x)) A120082 with 1's instead of 0's.
 * @author Gregory Morse
 */
public class A141588 extends A120082 {

  @Override
  public Z next() {
    final Z t = super.next();
    return t.isZero() ? Z.ONE : t;
  }
}
