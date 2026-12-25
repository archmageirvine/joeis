package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.recur.GraphDistanceSums;
import irvine.oeis.triangle.Triangle;

/**
 * A228314 Triangle read by rows: T(p,q)  (1&lt;=q&lt;=p) is the hyper-Wiener index of the Cartesian product of the cycles C(p) and C(q) (Torus Grid Graph).
 * @author Gregory Morse
 */
public class A228314 extends Triangle {

  /** Construct the sequence. */
  public A228314() {
    super(1);
  }

  @Override
  protected Z compute(final int row, final int column) {
    final int m = row + 1;
    final int n = column + 1;
    return GraphDistanceSums.hyperTorus(m, n);
  }
}
