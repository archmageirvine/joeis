package irvine.oeis.a052;

import irvine.math.graph.UnlabeledGraphCounts;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * A052283 Triangle read by rows: T(n,k) is the number of unlabeled directed graphs on n nodes with k arcs, k=0..n*(n-1).
 * @author Sean A. Irvine
 */
public class A052283 extends A052107 {

  /** Construct the sequence. */
  public A052283() {
    super(0);
  }

  // After Andrew Howroyd

  protected static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private Polynomial<Z> mRow = RING.zero();
  protected int mK = -1;
  protected int mM = 0;

  protected static Polynomial<Z> divide(final Polynomial<Z> p, final Z d) {
    final Polynomial<Z> q = RING.empty();
    for (final Z c : p) {
      q.add(c.divide(d));
    }
    return q;
  }

  protected Polynomial<Z> g(final int n) {
    return g(n, n * (n - 1));
  }

  protected Polynomial<Z> g(final int n, final int arcs) {
    return UnlabeledGraphCounts.digraphs(n, arcs);
  }

  @Override
  public Z next() {
    if (++mM > mRow.degree()) {
      if (++mK <= 1) {
        return Z.ONE;
      }
      mRow = g(mK);
      mM = 0;
    }
    return mRow.coeff(mM);
  }
}
