package irvine.oeis.a038;

import irvine.math.z.Z;

/**
 * A038074 Shifts left and changes sign under Weigh transform.
 * @author Sean A. Irvine
 */
public class A038074 extends A038073 {

  @Override
  protected Z term(final int n) {
    return super.term(n).negate();
  }

  @Override
  public Z next() {
    return super.next().negate();
  }
}
