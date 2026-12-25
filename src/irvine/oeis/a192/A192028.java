package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.recur.GraphDistanceSums;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A192028 Square array read by antidiagonals: W(n,m) (n &gt;= 1, m &gt;= 1) is the Wiener index of the graph G(n,m) obtained from the n-circuit graph by joining at each of its nodes a path with m nodes (n &gt;= 1, m &gt;= 1; if m=1, then the n-circuit is not modified).
 * @author Gregory Morse
 */
public class A192028 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A192028() {
    super(1, 1, 1, 1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return GraphDistanceSums.attached(m, n, GraphDistanceSums.path(n), n * (n - 1L) / 2, GraphDistanceSums.cycle(m), false);
  }
}
