package irvine.oeis.a083;

import irvine.math.z.Z;

/**
 * A083350 Integer coefficients of a power series A(x) such that A(x)^3 = A083349(x).
 * @author Sean A. Irvine
 */
public class A083350 extends A083349 {

  @Override
  protected Z select(final Z cube, final Z root) {
    return root;
  }
}
