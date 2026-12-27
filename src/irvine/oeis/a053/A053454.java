package irvine.oeis.a053;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.a054.A054733;

/**
 * A053454 Number of weakly connected digraphs with n arcs.
 * @author Sean A. Irvine
 */
public class A053454 extends A054733 {

  {
    setOffset(0);
  }

  private int mN = -1;

  protected Polynomial<Z> row(final int n) {
    return getRow(n);
  }

  protected Z count(final int n, final int arcs) {
    return arcs > (long) n * (n - 1) ? Z.ZERO : getRow(n, arcs).coeff(arcs - 1);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    // A weakly connected digraph with m arcs has at most m+1 vertices.
    for (int k = 2; k <= mN + 1; ++k) {
      sum = sum.add(count(k, mN));
    }
    return sum;
  }
}
