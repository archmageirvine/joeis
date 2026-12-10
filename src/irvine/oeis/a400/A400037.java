package irvine.oeis.a400;

import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * A400037 Denominators of the partial numerators in the Stieltjes continued fraction expansion of 2F1(-1/2, -1/2; 1; x) - 1.
 * @author Sean A. Irvine
 */
public class A400037 extends A400036 {

  @Override
  protected Z select(final Q n) {
    return n.den();
  }
}
