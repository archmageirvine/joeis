package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.recur.GraphDistanceSums;
import irvine.oeis.triangle.Triangle;

/**
 * A228313 Triangle read by rows: T(p,q)  (1&lt;=q&lt;=p) is the Wiener index of the Cartesian product of the cycles C(p) and C(q) (the torus grid graph).
 * @author Gregory Morse
 */
public class A228313 extends Triangle {

  /** Construct the sequence. */
  public A228313() {
    super(1);
  }

  @Override
  protected Z compute(final int row, final int column) {
    final int m = row + 1;
    final int n = column + 1;
    return GraphDistanceSums.product(m, n, GraphDistanceSums.cycle(m), GraphDistanceSums.cycle(n));
  }
}
