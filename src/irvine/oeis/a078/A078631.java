package irvine.oeis.a078;

import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * A078631 Denominators of coefficients of asymptotic expansion of probability p(n) (see A002816) in powers of 1/n.
 * @author Gregory Morse
 */
public class A078631 extends A078630 {

  @Override
  protected Z select(final Q q) {
    return q.den();
  }
}
