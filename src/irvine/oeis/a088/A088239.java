package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A088239 Triangle read by rows: T(n,k) is the number of primes not less than n-k and not greater than n+k, 0&lt;=k&lt;n.
 * @author Gregory Morse
 */
public class A088239 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A088239() {
    super(1, 1, 0, (n, k) ->
      Functions.PRIME_PI.z(Z.valueOf(n).add(k)).subtract(Functions.PRIME_PI.z(Z.valueOf(n).subtract(k)
        .subtract(1))));
  }
}
