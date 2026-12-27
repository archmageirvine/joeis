package irvine.oeis.a049;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunction1Sequence;

/**
 * A049597 Triangular array T(n,k) in which k-th column gives coefficients of sum of Gaussian polynomials [k,m] for m=0..k.
 * @author Sean A. Irvine
 */
public class A049597 extends MemoryFunction1Sequence<Polynomial<Z>> {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = 0;
  private int mM = -1;

  @Override
  protected Polynomial<Z> compute(final int n) {
    Polynomial<Z> den = RING.one();
    Polynomial<Z> sum = RING.zero();
    for (int r = 0; r <= n; ++r) {
      Polynomial<Z> num = RING.one();
      for (int k = n - r + 1; k <= n; ++k) {
        num = RING.multiply(num, RING.oneMinusXToTheN(k));
      }
      if (r > 0) {
        den = RING.multiply(den, RING.oneMinusXToTheN(r));
      }
      sum = RING.add(sum, SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(num, den), num.degree() - den.degree()));
    }
    //System.out.println(sum);
    return sum;
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return get(mM).coeff(mN - mM);
  }
}
