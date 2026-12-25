package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A371395 Triangle read by rows: T(n, k) = binomial(n + k, k) * binomial(2*n - k, n - k) / (n + 1).
 * @author Gregory Morse
 */
public class A371395 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A371395() {
    super(0, 0, 0, (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(n).add(k), Z.valueOf(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).subtract(k), Z.valueOf(n).subtract(k))), Z.valueOf(n).add(1)).toZ());
  }
}
