package irvine.oeis.a334;

import irvine.math.lattice.GridPointLines;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A334705 Triangle read by rows: T(n,k) (1 &lt;= k &lt;= n) = number of ways to choose three points from an n X k grid of points which are the vertices of a triangle of nonzero area.
 * @author Gregory Morse
 */
public class A334705 extends LambdaTriangle {

  /** Construct the sequence. */
  public A334705() {
    super(1, 1, 1, GridPointLines::triangles);
  }
}
