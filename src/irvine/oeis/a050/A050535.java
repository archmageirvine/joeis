package irvine.oeis.a050;

import irvine.math.graph.UnlabeledGraphCounts;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a054.A054733;
import irvine.oeis.transform.EulerTransform;

/**
 * A050535 Number of loopless multigraphs on infinite set of nodes with n edges.
 * @author Sean A. Irvine
 */
public class A050535 extends Sequence0 {

  // First separate the connected components by vertex and edge counts.
  private static final class Connected extends A054733 {
    private int mN = 0;

    private Connected() {
      setOffset(1);
    }

    @Override
    protected Polynomial<Z> g(final int n, final int edges) {
      return UnlabeledGraphCounts.multigraphs(n, edges);
    }

    @Override
    public Z next() {
      ++mN;
      Z sum = Z.ZERO;
      // A connected component with m edges uses at most m+1 vertices.
      for (int k = 2; k <= mN + 1; ++k) {
        sum = sum.add(getRow(k, mN).coeff(mN - 1));
      }
      return sum;
    }
  }

  private final EulerTransform mEuler = new EulerTransform(new Connected());
  private int mN = -1;

  @Override
  public Z next() {
    return ++mN == 0 ? Z.ONE : mEuler.next();
  }
}
