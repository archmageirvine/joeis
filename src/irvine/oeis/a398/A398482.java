package irvine.oeis.a398;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A398482 Triangle read by rows: T(n, k) = n^k * (1 + n)^(n - k).
 * @author Gregory Morse
 */
public class A398482 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A398482() {
    super(0, 0, 0, (n, k) -> new Q(Z.valueOf(n).pow(k)).multiply(new Q(Z.valueOf(1).add(n)).pow(Z.valueOf(n).subtract(k).longValueExact())).toZ());
  }
}
