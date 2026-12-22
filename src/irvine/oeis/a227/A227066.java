package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A227066 Number of primes between n and 2n inclusive equals the number of primes between 2n and 3n inclusive.
 * @author Gregory Morse
 */
public class A227066 extends FilterSequence {

  /** Construct the sequence. */
  public A227066() {
    super(1, new LambdaSequence(4, Z::valueOf), n ->
      Functions.PRIME_PI.z(n.multiply(3)).add(Functions.PRIME_PI.z(n
        .subtract(1))).equals(Functions.PRIME_PI.z(n.multiply(2)).multiply(2)));
  }
}
