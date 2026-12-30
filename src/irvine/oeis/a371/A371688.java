package irvine.oeis.a371;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a000.A000364;
import irvine.oeis.triangle.Triangle;

/**
 * A371688 Triangle read by rows: T(n, k) = (2*n + 1)! * [y^(2*k)] [x^(2*n+1)] arctan(sec(x*y)*sinh(x)).
 * @author Gregory Morse
 */
public class A371688 extends Triangle {

  private final A000364 mSecant = new A000364();
  private Z mEuler;

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      mEuler = mSecant.next();
    }
    return Binomial.binomial(2L * n + 1, 2L * k).multiply(((n - k) & 1) == 0 ? mEuler : mEuler.negate());
  }
}
