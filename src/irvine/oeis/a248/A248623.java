package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A248623 Triangle T(n,k) read by rows, of number of primes in interval [k*n, (k+1)*n] exclusive, n&gt;=k.
 * @author Gregory Morse
 */
public class A248623 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A248623() {
    super(1, 1, 1, (n, k) ->
      Functions.PRIME_PI.z(Z.valueOf(k).add(1).multiply(n)).subtract(Functions.PRIME_PI.z(Z.valueOf(n)
        .multiply(k))).subtract(Z.valueOf(k).add(1).multiply(n).isProbablePrime() ? Z.ONE : Z.ZERO));
  }
}
