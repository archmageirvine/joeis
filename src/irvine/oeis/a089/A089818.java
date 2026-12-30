package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A089818 T(n,k) = number of subsets of {1,..., n} containing exactly k primes, triangle read by rows, 0&lt;=k&lt;n.
 * @author Gregory Morse
 */
public class A089818 extends LambdaTriangle {

  /** Construct the sequence. */
  public A089818() {
    super(1, 1, 0, (n, k) -> {
      final int primes = Functions.PRIME_PI.i(n);
      return Binomial.binomial(primes, k).shiftLeft(n - primes);
    });
  }
}
