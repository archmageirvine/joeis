package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A104289 Number of primes between n*prime(n) and n*prime(n+1).
 * @author Gregory Morse
 */
public class A104289 extends LambdaSequence {

  /** Construct the sequence. */
  public A104289() {
    super(1, n ->
      Z.valueOf(n).equals(Z.ONE) ? Z.ZERO : Functions.PRIME_PI.z(Functions.PRIME.z(Z.valueOf(n).add(1))
        .multiply(n)).subtract(Functions.PRIME_PI.z(Functions.PRIME.z(n).multiply(n))));
  }
}
