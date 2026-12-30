package irvine.oeis.a351;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A351058 Number of numbers &lt;= n that are either nonprime divisors of n or primes not dividing n.
 * @author Gregory Morse
 */
public class A351058 extends LambdaSequence {

  /** Construct the sequence. */
  public A351058() {
    super(1, n -> Functions.SIGMA0.z(n).add(Functions.PRIME_PI.z(n)).subtract(Functions.OMEGA.z(n).multiply2()));
  }
}
