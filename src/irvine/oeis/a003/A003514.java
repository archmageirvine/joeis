package irvine.oeis.a003;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A003514 Number of series-reduced labeled graphs with n nodes.
 * @author Sean A. Irvine
 */
public class A003514 extends Sequence0 {

  protected static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private int mN = -1;

  protected Polynomial<Q> egf(final int n) {
    Polynomial<Q> egf = RING.zero();
    for (int k = 0; k <= n; ++k) {
      // The k-th summand is x^k F(x), b = binom(k, 2), with
      // 2(1+x)^2 F'(x) = (-2b + 2kx + (k-1)x^2 - x^3) F(x).
      final long b = (long) k * (k - 1) / 2;
      final Polynomial<Q> f = RING.empty();
      f.add(new Q(Z.ONE.shiftLeft(b), Functions.FACTORIAL.z(k)));
      for (int j = 0; j < n - k; ++j) {
        f.add(f.coeff(j).multiply(-2 * b - 4L * j)
          .add(f.coeff(j - 1).multiply(2L * (k - j + 1)))
          .add(f.coeff(j - 2).multiply(k - 1))
          .subtract(f.coeff(j - 3)).divide(2L * (j + 1)));
      }
      egf = RING.add(egf, f.shift(k));
    }
    return egf;
  }

  @Override
  public Z next() {
    ++mN;
    return egf(mN).coeff(mN).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
