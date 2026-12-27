package irvine.oeis.a089;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A089083 T(n,k) = (floor(k*n/2) * ceiling(k*n/2))^2, triangular array read by rows, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A089083 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A089083() {
    super(1, 1, 1, (n, k) ->
      new Q(Z.valueOf(k).multiply(n), 2).floor().square().multiply(new Q(Z.valueOf(k).multiply(n),
        2).ceiling().square()));
  }
}
