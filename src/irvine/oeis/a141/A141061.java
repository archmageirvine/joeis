package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A141061 Number of primes between n*p(n) and (n+1)*p(n+1), where p(n) is the n-th prime.
 * @author Gregory Morse
 */
public class A141061 extends LambdaSequence {

  /** Construct the sequence. */
  public A141061() {
    super(1, n ->
      Functions.PRIME_PI.z(Z.valueOf(n).add(1).multiply(Functions.PRIME.z(Z.valueOf(n).add(1))))
        .subtract(Functions.PRIME_PI.z(Functions.PRIME.z(n).multiply(n))));
  }
}
