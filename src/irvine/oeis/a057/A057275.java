package irvine.oeis.a057;

import java.util.ArrayList;
import java.util.List;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * A057275 Triangle T(n,k) of number of unilaterally connected digraphs on n labeled nodes and with k arcs, k=0..n*(n-1).
 * @author Sean A. Irvine
 */
public class A057275 extends A057273 {

  private final List<List<Polynomial<Z>>> mRows = new ArrayList<>();
  private int mN = 0;
  private int mM = 0;
  private Polynomial<Z> mRow;

  private Polynomial<Z> unilaterally(final int n) {
    // Strong components form a chain. Require at least one arc
    // from the first component (size k) to the second (size j).
    final List<Polynomial<Z>> row = new ArrayList<>();
    Polynomial<Z> sum = ARCS.zero();
    for (int k = 1; k <= n; ++k) {
      final int r = n - k;
      Polynomial<Z> suffix = r == 0 ? ARCS.one() : ARCS.zero();
      for (int j = 1; j <= r; ++j) {
        final Polynomial<Z> a = ARCS.pow(ARCS.onePlusXToTheN(1), (long) k * (r - j));
        final Polynomial<Z> b = ARCS.subtract(ARCS.pow(ARCS.onePlusXToTheN(1), (long) k * j), ARCS.one());
        suffix = ARCS.add(suffix, ARCS.multiply(ARCS.multiply(a, b), mRows.get(r - 1).get(j - 1)));
      }
      final Polynomial<Z> t = ARCS.multiply(ARCS.multiply(strong(k), suffix), Binomial.binomial(n, k));
      row.add(t);
      sum = ARCS.add(sum, t);
    }
    mRows.add(row);
    return sum;
  }

  @Override
  public Z next() {
    if (++mM > mN * (mN - 1)) {
      mRow = unilaterally(++mN);
      mM = 0;
    }
    return mRow.coeff(mM);
  }
}
