package irvine.oeis.a073;

import irvine.math.z.Z;

/**
 * A073079 Generating function satisfies A(x) = exp(A(x)x + 3A(x^2)x^2/2 + A(x^3)x^3/3 + 3A(x^4)x^4/4 +...).
 * @author Sean A. Irvine
 */
public class A073079 extends A073063 {

  @Override
  protected Z weight(final int k) {
    return (k & 1) == 0 ? Z.THREE : Z.ONE;
  }
}
