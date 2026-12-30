package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A256485 Primes p for which there are more primes in range [p^2, p*nextprime(p)] than in range [p*nextprime(p), nextprime(p)^2], where nextprime(p) gives the next prime after prime p.
 * @author Gregory Morse
 */
public class A256485 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A256485() {
    super(1, new A256475(), t -> Functions.PRIME.z(t));
  }
}
