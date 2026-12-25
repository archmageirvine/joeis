package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.recur.GraphDistanceSums;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A192026 Square array read by antidiagonals: W(n,m) (n &gt;= 3, m &gt;= 1) is the Wiener index of the graph G(n,m) obtained from an n-wheel graph by adjoining m pendant edges at each node of the cycle.
 * @author Gregory Morse
 */
public class A192026 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A192026() {
    super(3, 3, 1, 1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return GraphDistanceSums.attached(m, n + 1L, Z.valueOf(n).square(), n, Z.valueOf(m).multiply(m - 2L), true);
  }
}
