package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.recur.GraphDistanceSums;
import irvine.oeis.triangle.Triangle;

/**
 * A143368 Triangle read by rows: T(n,k) is the Wiener index of a k X n grid (i.e., P_k X P_n, where P_m is the path graph on m vertices; 1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A143368 extends Triangle {

  /** Construct the sequence. */
  public A143368() {
    super(1);
  }

  @Override
  protected Z compute(final int row, final int column) {
    final int m = row + 1;
    final int n = column + 1;
    return GraphDistanceSums.product(m, n, GraphDistanceSums.path(m), GraphDistanceSums.path(n));
  }
}
