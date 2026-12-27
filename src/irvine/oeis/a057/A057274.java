package irvine.oeis.a057;

import java.util.ArrayList;
import java.util.List;

import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * A057274 Triangle T(n,k) of the number of digraphs with a source on n labeled nodes with k arcs, k=0..n*(n-1).
 * @author Sean A. Irvine
 */
public class A057274 extends A057273 {

  private int mN = 0;
  private int mM = 0;
  private Polynomial<Z> mRow;

  protected List<Polynomial<Q>> lambda(final int t, final int n, final Polynomial<Q> e, final int m) {
    final List<Polynomial<Q>> v = new ArrayList<>();
    for (int k = 0; k <= n; ++k) {
      Polynomial<Q> ep = RING_Y.pow(e, (long) k * (k + t - 1), m);
      for (int j = 0; j < k; ++j) {
        ep = RING_Y.subtract(ep, RING_Y.multiply(RING_Y.multiply(RING_Y.pow(e, (long) (k - 1) * (k - j), m), new Q(Binomial.binomial(k, j))), v.get(j), m));
      }
      v.add(ep);
    }
    return v;
  }

  @Override
  public Z next() {
    if (++mM > mN * (mN - 1)) {
      mRow = initially(++mN);
      mM = 0;
    }
    return mRow.coeff(mM);
  }
}
