package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A094933 Primes prime(k) such that (prime(k-1) + prime(k+1) + prime(k+2))/prime(k) = 3.
 * @author Gregory Morse
 */
public class A094933 extends FilterSequence {

  /** Construct the sequence. */
  public A094933() {
    super(1, new A000040().skip(1), n ->
      Functions.PRIME.z(Functions.PRIME_PI.z(n).subtract(1))
        .add(Functions.PRIME.z(Functions.PRIME_PI.z(n).add(1)))
        .add(Functions.PRIME.z(Functions.PRIME_PI.z(n).add(2))).equals(n.multiply(3)));
  }
}
