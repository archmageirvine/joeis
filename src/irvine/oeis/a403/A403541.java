package irvine.oeis.a403;

import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * A403541 allocated for David Ulgenes.
 * @author Sean A. Irvine
 */
public class A403541 extends A403540 {

  @Override
  protected Z select(final Q n) {
    return n.den();
  }
}
