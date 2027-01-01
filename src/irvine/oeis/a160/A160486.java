package irvine.oeis.a160;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A160486 Triangle of polynomial coefficients related to the o.g.f.s. of the RBS1 polynomials.
 * @author Gregory Morse
 */
public class A160486 extends Triangle {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final List<Polynomial<Z>> mP = new ArrayList<>();

  /** Construct the sequence. */
  public A160486() {
    setOffset(1);
    hasRAM(false);
    mP.add(RING.one());
  }

  @Override
  protected Z compute(final int n, final int k) {
    // Invert the exponential series for cosh(x*s) - sinh(x*s)/s, s^2 = 1-t.
    while (mP.size() <= 2 * n) {
      final int m = mP.size();
      Polynomial<Z> sum = RING.zero();
      for (int i = 1; i <= m; ++i) {
        final Polynomial<Z> term = RING.multiply(RING.multiply(mP.get(m - i), RING.pow(Polynomial.create(1, -1), i / 2)), Functions.BINOMIAL.z(m, i));
        sum = (i & 1) == 0 ? RING.subtract(sum, term) : RING.add(sum, term);
      }
      mP.add(sum);
    }
    return mP.get(2 * n).coeff(k);
  }
}
