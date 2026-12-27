package irvine.oeis.a060;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A060514 Triangle T(n,k) of series-reduced (or homeomorphically irreducible) labeled graphs with n nodes and k edges, k=0..binomial(n,2).
 * @author Sean A. Irvine
 */
public class A060514 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = 0;
  private int mM = -1;
  private Polynomial<Z> mRow = RING.one();

  // Inclusion-exclusion on vertices of degree two. Their induced components
  // are cycles or paths; each end of a path attaches to a free vertex.
  private Polynomial<Z> row(final int n) {
    Polynomial<Z> sum = RING.zero();
    for (int k = 0; k <= n; ++k) {
      final long pairs = (long) k * (k - 1) / 2;
      final List<Polynomial<Z>> p = new ArrayList<>();
      p.add(RING.pow(RING.onePlusXToTheN(1), pairs));
      for (int j = 1; j <= n - k; ++j) {
        // An isolated marked vertex has two distinct free neighbors.
        Polynomial<Z> t = RING.multiply(p.get(j - 1).shift(2), Z.valueOf(pairs));
        for (int i = 2; i <= j; ++i) {
          final Z choose = Binomial.binomial(j - 1, i - 1);
          final Polynomial<Z> prev = p.get(j - i).shift(i);
          final Z paths = Functions.FACTORIAL.z(i).divide2().multiply((long) k * k);
          t = RING.add(t, RING.multiply(prev.shift(1), choose.multiply(paths)));
          if (i >= 3) {
            t = RING.add(t, RING.multiply(prev, choose.multiply(Functions.FACTORIAL.z(i - 1).divide2())));
          }
        }
        p.add(t);
      }
      sum = RING.signedAdd(((n - k) & 1) == 0, sum, RING.multiply(p.get(n - k), Binomial.binomial(n, k)));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mM > mN * (mN - 1) / 2) {
      mRow = row(++mN);
      mM = 0;
    }
    return mRow.coeff(mM);
  }
}
