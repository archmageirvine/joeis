package irvine.oeis.a059;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.graph.IndependencePolynomial;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A059090 Triangle T(n,m) giving number of m-element intersecting antichains on a labeled n-set or n-variable Boolean functions with m nonzero values in the Post class F(7,2), m=0,.., A037952(n).
 * @author Gregory Morse
 */
public class A059090 extends Sequence0 {

  private int mN = -1;
  private int mM = 0;
  private int mWidth = -1;
  private Polynomial<Z> mRow;

  @Override
  public Z next() {
    if (mM > mWidth) {
      if (++mN >= 8) {
        // IndependencePolynomial uses long counters.
        throw new UnsupportedOperationException();
      }
      final Graph g = GraphFactory.create((1 << mN) - 1);
      // The vertices are nonempty subsets. Two cannot coexist if
      // they are disjoint or one contains the other.
      for (int i = 1; i <= g.order(); ++i) {
        for (int j = 1; j < i; ++j) {
          if ((i & j) == 0 || (i & j) == j) {
            g.addEdge(i - 1, j - 1);
          }
        }
      }
      mRow = IndependencePolynomial.getPolynomial(g);
      mWidth = mN == 0 ? 0 : Binomial.binomial(mN, (mN - 1) / 2).intValueExact();
      mM = 0;
    }
    return mRow.coeff(mM++);
  }
}
