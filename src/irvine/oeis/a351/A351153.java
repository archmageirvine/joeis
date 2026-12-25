package irvine.oeis.a351;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A351153 Triangle read by rows: T(n, k) = n*(k - 1) - k*(k - 3)/2 with 0 &lt; k &lt;= n.
 * @author Gregory Morse
 */
public class A351153 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A351153() {
    super(1, 1, 1, (n, k) -> new Q(Z.valueOf(k).subtract(1).multiply(n)).subtract(new Q(Z.valueOf(k).subtract(3).multiply(k), 2)).toZ());
  }
}
