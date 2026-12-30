package irvine.oeis.a342;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;

/**
 * A342985 Triangle read by rows: T(n,k) is the number of tree-rooted loopless planar maps with n edges, k faces and no isthmuses, n &gt;= 0, k = 1..n+1.
 * @author Gregory Morse
 */
public class A342985 extends A342987 {

  @Override
  protected Polynomial<Z> h(final int n) {
    // Omit both one-edge blocks before reassembling the map.
    return powerTerm(XRING.subtract(g(n), XRING.monomial(YRING.onePlusXToTheN(1), 1)), n, 2 * n + 1);
  }
}
