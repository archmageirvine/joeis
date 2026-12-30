package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A256484 Primes p for which there are at least as many primes in the range [p*nextprime(p), nextprime(p)^2] as in the range [p^2, p*nextprime(p)], where nextprime(p) gives the next prime after prime p.
 * @author Gregory Morse
 */
public class A256484 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A256484() {
    super(1, new A256474(), t -> Functions.PRIME.z(t));
  }
}
