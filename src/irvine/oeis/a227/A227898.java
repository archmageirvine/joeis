package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A227898 Number of primes p &lt; n with p + 6 and n + (n - p)^2 both prime.
 * @author Gregory Morse
 */
public class A227898 extends LambdaSequence {

  /** Construct the sequence. */
  public A227898() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.valueOf(n).subtract(1)).longValueExact(),
        i -> (Functions.PRIME.z(i).add(6).isProbablePrime() && Z.valueOf(n)
        .subtract(Functions.PRIME.z(i)).square().add(n).isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
