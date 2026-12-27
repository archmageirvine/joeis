package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A227899 Number of primes p &lt; n with 3*p - 4 and n^2 + (n - p)^2 both prime.
 * @author Gregory Morse
 */
public class A227899 extends LambdaSequence {

  /** Construct the sequence. */
  public A227899() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.valueOf(n).subtract(1)).longValueExact(),
        i -> (Functions.PRIME.z(i).multiply(3).subtract(4).isProbablePrime() && Z.valueOf(n).square()
        .add(Z.valueOf(n).subtract(Functions.PRIME.z(i)).square()).isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
