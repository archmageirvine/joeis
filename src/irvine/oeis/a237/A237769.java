package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A237769 Number of primes p &lt; n with pi(n-p) - 1 and pi(n-p) + 1 both prime, where pi(.) is given by A000720.
 * @author Gregory Morse
 */
public class A237769 extends LambdaSequence {

  /** Construct the sequence. */
  public A237769() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.valueOf(n).subtract(1)).longValueExact(),
        k -> (Functions.PRIME_PI.z(Z.valueOf(n).subtract(Functions.PRIME.z(k)))
        .subtract(1).isProbablePrime() && Functions.PRIME_PI.z(Z.valueOf(n)
        .subtract(Functions.PRIME.z(k))).add(1).isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
