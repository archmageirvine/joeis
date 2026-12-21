package irvine.oeis.a096;

import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * A096625 Denominators of the Riemann prime counting function.
 * @author Gregory Morse
 */
public class A096625 extends A096624 {

  @Override
  protected Z select(final Q sum) {
    return sum.den();
  }
}
