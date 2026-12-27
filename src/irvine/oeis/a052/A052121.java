package irvine.oeis.a052;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A052121 Triangle of coefficients of polynomials enumerating trees with n labeled nodes by inversions.
 * @author Sean A. Irvine
 */
public class A052121 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final List<Polynomial<Z>> mConnected = new ArrayList<>();
  private Z[] mRow = new Z[0];
  private int mM = 0;

  private Z[] row(final int n) {
    // Split off the component of vertex 1, with y = 1 + edge weight.
    Polynomial<Z> p = RING.monomial(Z.ONE, n * (n - 1) / 2);
    for (int j = 1; j < n; ++j) {
      final Polynomial<Z> t = mConnected.get(j - 1).shift((n - j) * (n - j - 1) / 2);
      p = RING.subtract(p, RING.multiply(t, Binomial.binomial(n - 1, j - 1)));
    }
    mConnected.add(p);
    // Divide by (y-1)^(n-1), since every connected graph has at least n-1 edges.
    final Z[] row = p.toArray(new Z[0]);
    for (int j = 1; j < n; ++j) {
      for (int k = row.length - 2; k >= j - 1; --k) {
        row[k] = row[k].add(row[k + 1]);
      }
    }
    return row;
  }

  @Override
  public Z next() {
    if (++mM >= mRow.length) {
      mM = mConnected.size();
      mRow = row(mM + 1);
    }
    return mRow[mM];
  }
}
