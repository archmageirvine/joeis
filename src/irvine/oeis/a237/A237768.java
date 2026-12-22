package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A237768 Number of primes p &lt; n with pi(n-p) a Sophie Germain prime, where pi(.) is given by A000720.
 * @author Gregory Morse
 */
public class A237768 extends LambdaSequence {

  /** Construct the sequence. */
  public A237768() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.valueOf(n).subtract(1)).longValueExact(),
        k -> (Functions.PRIME_PI.z(Z.valueOf(n)
        .subtract(Functions.PRIME.z(k))).isProbablePrime() && Functions.PRIME_PI.z(Z.valueOf(n)
        .subtract(Functions.PRIME.z(k))).multiply(2).add(1).isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
