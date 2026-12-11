package irvine.oeis.a334;

import irvine.math.lattice.GridPointLines;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A334704 Triangle read by rows: T(n,k) (1 &lt;= k &lt;= n) = number of ways to choose three collinear points from an n X k grid of points.
 * @author Gregory Morse
 */
public class A334704 extends LambdaTriangle {

  /** Construct the sequence. */
  public A334704() {
    super(1, 1, 1, GridPointLines::collinearTriples);
  }
}
