package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.recur.GraphDistanceSums;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A192029 Square array read by antidiagonals: W(n,m) (n &gt;= 3, m &gt;= 1) is the Wiener index of the graph G(n,m) obtained from an n-wheel graph by adjoining at each of its n rim nodes a path with m nodes (if m=1, then the n-wheel is not modified).
 * @author Gregory Morse
 */
public class A192029 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A192029() {
    super(3, 3, 1, 1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return GraphDistanceSums.attached(m, n, GraphDistanceSums.path(n), n * (n - 1L) / 2, Z.valueOf(m).multiply(m - 2L), true);
  }
}
