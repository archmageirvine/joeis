package irvine.oeis.a143;

import irvine.math.z.Z;

/**
 * A143053 a(n) = A143051(A143051(n)).
 * @author Gregory Morse
 */
public class A143053 extends A143051 {

  @Override
  public Z a(final Z n) {
    return super.a(super.a(n));
  }
}
