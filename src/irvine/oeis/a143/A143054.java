package irvine.oeis.a143;

import irvine.math.z.Z;

/**
 * A143054
 * @author Gregory Morse
 */
public class A143054 extends A143052 {

  @Override
  public Z a(final Z n) {
    return super.a(super.a(n));
  }
}
