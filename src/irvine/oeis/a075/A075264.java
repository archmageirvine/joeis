package irvine.oeis.a075;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a053.A053657;

/**
 * A075264 Triangle of numerators of coefficients, where the n-th row forms the polynomial in z, P(n,z), that is the coefficient of x^n in {-log(1-x)/x}^z, for n &gt; 0. The denominator for all the terms in the n-th row is A053657(n).
 * @author Sean A. Irvine
 */
public class A075264 extends Sequence1 {

  private static final PolynomialRing<Q> RING = new PolynomialRing<>("z", Rationals.SINGLETON);
  private final DirectSequence mD = DirectSequence.create(new A053657());
  private int mN = 0;
  private int mM = 0;
  private final List<Polynomial<Q>> mRows = new ArrayList<>();

  {
    mRows.add(RING.one());
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 1;
      // For F = -log(1-x)/x and P = F^z compare coefficients in F P' = z F' P.
      Polynomial<Q> row = RING.zero();
      for (int j = 1; j <= mN; ++j) {
        final Polynomial<Q> p = mRows.get(mN - j);
        row = RING.add(row, RING.multiply(p.shift(1), new Q(j, j + 1)));
        row = RING.add(row, RING.multiply(p, new Q(j - mN, j + 1)));
      }
      mRows.add(RING.multiply(row, new Q(1, mN)));
    }
    return mRows.get(mN).coeff(mM).multiply(mD.a(mN + 1)).num();
  }
}
