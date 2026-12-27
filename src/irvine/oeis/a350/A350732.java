package irvine.oeis.a350;

import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;

/**
 * A350732 Triangle read by rows: T(n,k) is the number of weakly connected oriented graphs on n labeled nodes with k arcs, n &gt;= 0, k=0..n*(n-1)/2.
 * @author Gregory Morse
 */
public class A350732 extends A350731 {
  @Override
  protected Polynomial<Q> row(final int n, final int m, final Polynomial<Q> e) {
    // Logarithmic derivative: A' = C' A for all and connected graphs.
    final Polynomial<Polynomial<Q>> all = digraphEgf(n, m, e);
    final Polynomial<Polynomial<Q>> connected = RING.empty();
    connected.add(RING_Y.zero());
    for (int k = 1; k <= n; ++k) {
      Polynomial<Q> t = all.coeff(k);
      for (int j = 1; j < k; ++j) {
        final Polynomial<Q> p = RING_Y.multiply(connected.coeff(j), all.coeff(k - j), m);
        t = RING_Y.subtract(t, RING_Y.multiply(p, new Q(j, k)));
      }
      connected.add(t);
    }
    return connected.coeff(n);
  }
}
