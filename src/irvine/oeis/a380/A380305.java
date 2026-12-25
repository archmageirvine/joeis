package irvine.oeis.a380;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A380305 Triangle read by rows: T(n,k) = (n - floor((n - k)/k)) mod k, for 0 &lt; k &lt;= n.
 * @author Gregory Morse
 */
public class A380305 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A380305() {
    super(1, 1, 1, (n, k) -> Z.valueOf(n).subtract(new Q(Z.valueOf(n).subtract(k), k).floor()).mod(Z.valueOf(k)));
  }
}
