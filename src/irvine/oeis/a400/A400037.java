package irvine.oeis.a400;

import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * A400037 allocated for Sebastian Oertel.
 * @author Sean A. Irvine
 */
public class A400037 extends A400036 {

  @Override
  protected Z select(final Q n) {
    return n.den();
  }
}
