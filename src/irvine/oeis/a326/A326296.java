package irvine.oeis.a326;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A326296 Triangle of numbers T(n,k) = 2*floor(k/2)*(n-k) + ceiling((k-1)^2/2), 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A326296 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A326296() {
    super(1, 1, 1, (n, k) -> new Q(k, 2).floor().multiply(2).multiply(Z.valueOf(n).subtract(k)).add(new Q(Z.valueOf(k).subtract(1).square(), 2).ceiling()));
  }
}
