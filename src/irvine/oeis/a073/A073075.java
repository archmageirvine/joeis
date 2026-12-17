package irvine.oeis.a073;

import irvine.math.z.Z;

/**
 * A073075 Generating function satisfies A(x) = exp(2*A(x)*x + 2*A(x^3)*x^3/3 + 2*A(x^5)*x^5/5 + 2*A(x^7)*x^7/7 +...).
 * @author Sean A. Irvine
 */
public class A073075 extends A073063 {

  @Override
  protected Z weight(final int k) {
    return (k & 1) == 0 ? Z.ZERO : Z.TWO;
  }
}
