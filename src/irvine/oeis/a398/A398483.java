package irvine.oeis.a398;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A398483 Triangle read by rows: T(n, k) = n^k * (n - 1)^(n - k).
 * @author Gregory Morse
 */
public class A398483 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A398483() {
    super(0, 0, 0, (n, k) -> new Q(Z.valueOf(n).pow(k)).multiply(new Q(Z.valueOf(n).subtract(1)).pow(Z.valueOf(n).subtract(k).longValueExact())).toZ());
  }
}
