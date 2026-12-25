package irvine.oeis.a096;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A096948 Triangular table read by rows: T(n,m) = number of rectangles found in an n X m rectangle built from 1 X 1 squares, 1 &lt;= m &lt;= n.
 * @author Gregory Morse
 */
public class A096948 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A096948() {
    super(1, 1, 1, (n, m) -> ((Z.valueOf(m).compareTo(Z.valueOf(n)) > 0) ? new Q(Z.valueOf(0)) : new Q(Z.valueOf(n).add(1).multiply(n).multiply(m).multiply(Z.valueOf(m).add(1)), 4)).toZ());
  }
}
