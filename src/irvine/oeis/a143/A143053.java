package irvine.oeis.a143;

import irvine.math.z.Z;

/**
 * A143053
 * @author Gregory Morse
 */
public class A143053 extends A143051 {

  @Override
  public Z a(final Z n) {
    return super.a(super.a(n));
  }
}
