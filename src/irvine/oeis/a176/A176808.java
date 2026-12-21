package irvine.oeis.a176;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176808 Triangle read by rows: T(n,m)=Floor[(n - 1)/m], 1&lt;=m&lt;=n.
 * @author Gregory Morse
 */
public class A176808 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176808() {
    super(1, 1, 1, (n, k) -> new Q(Z.valueOf(n).subtract(1), k).floor());
  }
}
