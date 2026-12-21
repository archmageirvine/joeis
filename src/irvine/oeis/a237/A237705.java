package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A237705 Number of primes p &lt; n with pi(n-p) prime, where pi(.) is given by A000720.
 * @author Gregory Morse
 */
public class A237705 extends LambdaSequence {

  /** Construct the sequence. */
  public A237705() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.valueOf(n).subtract(1)).longValueExact(),
        k -> Functions.PRIME_PI.z(Z.valueOf(n)
        .subtract(Functions.PRIME.z(k))).isProbablePrime() ? Z.ONE : Z.ZERO));
  }
}
