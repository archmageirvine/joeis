package irvine.oeis.a107;

import irvine.math.lattice.GridPointLines;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A107348 Triangle read by rows: T(m,n) = number of different lines in a rectangular m X n array of points with integer coordinates (x,y): 0 &lt;= x &lt;= m, 0 &lt;= y &lt;= n.
 * @author Gregory Morse
 */
public class A107348 extends LambdaTriangle {

  /** Construct the sequence. */
  public A107348() {
    super(0, (n, k) -> GridPointLines.lines(n + 1, k + 1));
  }
}
