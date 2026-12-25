package irvine.oeis.a397;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A397284 Triangle read by rows: T(n, k) = 2^n * P_{n, k}(1/2) where P_{n, k}(x) = x * (n - k + x)^(n - k - 1) * binomial(n, k).
 * @author Gregory Morse
 */
public class A397284 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A397284() {
    super(0, 0, 0, (n, k) -> new Q(Z.ONE.shiftLeft(k)).multiply(new Q(Z.valueOf(n).subtract(k).multiply(2).add(1)).pow(Z.valueOf(n).subtract(k).subtract(1).longValueExact())).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).toZ());
  }
}
