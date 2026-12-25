package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A339492 T(n, k) = tau(k) + floor(n/k) - 1, where tau = A000005. Triangle read by rows.
 * @author Gregory Morse
 */
public class A339492 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A339492() {
    super(1, 1, 1, (n, k) -> Functions.SIGMA0.z(k).add(new Q(n, k).floor()).subtract(1));
  }
}
