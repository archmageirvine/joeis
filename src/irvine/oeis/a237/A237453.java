package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A237453 Number of primes p &lt; n with p*n + pi(p) prime, where pi(.) is given by A000720.
 * @author Gregory Morse
 */
public class A237453 extends LambdaSequence {

  /** Construct the sequence. */
  public A237453() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.valueOf(n).subtract(1)).longValueExact(),
        k -> Functions.PRIME.z(k).multiply(n).add(k).isProbablePrime() ? Z.ONE : Z.ZERO));
  }
}
