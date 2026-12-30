package irvine.oeis.a283;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A283235 Triangle read by rows: n-th row gives the numbers of primes p such that p*prime(k) &lt;= prime(n)^2, k=1..n.
 * @author Gregory Morse
 */
public class A283235 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A283235() {
    super(1, 1, 1, (n, k) -> Functions.PRIME_PI.z(Functions.PRIME.z(n).square().divide(Functions.PRIME.z(k))));
  }
}
