package irvine.oeis.a291;

import irvine.math.polynomial.EulerPolynomials;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A291982 a(n) = Euler(n, n+1) * 2^valuation(n+1, 2), where Euler(n, x) denotes the Euler polynomial.
 * @author Gregory Morse
 */
public class A291982 extends Sequence0 {
  private int mN = -1;

  @Override
  public Z next() {
    final long x = ++mN + 1L;
    return EulerPolynomials.eval(mN, new Q(x)).multiply(Z.valueOf(x & -x)).toZ();
  }
}
