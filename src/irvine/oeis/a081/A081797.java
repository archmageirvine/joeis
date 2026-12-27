package irvine.oeis.a081;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.ChebyshevPolynomials;
import irvine.math.polynomial.CyclotomicPolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A081797 Maximal coefficient (in absolute value) of the minimal polynomial P with integer coefficients such that P(sin(Pi/n)) = 0.
 * @author Gregory Morse
 */
public class A081797 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final ChebyshevPolynomials mT = new ChebyshevPolynomials(1);
  private int mN = 0;

  @Override
  public Z next() {
    // sin(pi/n) = cos(2*pi*(n-2)/(4n)). Pair reciprocal powers in
    // z^(-m)*Phi_d(z), replacing z^k+z^(-k) by 2*T_k(x).
    if (++mN <= 2) {
      return Z.ONE;
    }
    final long d = 4L * mN / Functions.GCD.l(4L * mN, mN - 2L);
    final Polynomial<Z> phi = CyclotomicPolynomials.cyclotomic(d);
    final int m = phi.degree() / 2;
    Polynomial<Z> p = Polynomial.create(phi.coeff(m));
    for (int k = 1; k <= m; ++k) {
      p = RING.add(p, RING.multiply(mT.getValue(k), phi.coeff(m + k).multiply2()));
    }
    Z height = Z.ZERO;
    Z content = Z.ZERO;
    for (final Z c : p) {
      height = height.max(c.abs());
      content = content.gcd(c);
    }
    return height.divide(content);
  }
}
