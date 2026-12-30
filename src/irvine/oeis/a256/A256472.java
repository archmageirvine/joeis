package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A256472 Primes p for which there are exactly as many primes in the range [p^2, p*nextprime(p)] as there are in the range [p*nextprime(p), nextprime(p)^2], where nextprime(p) gives the next prime after prime p.
 * @author Gregory Morse
 */
public class A256472 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A256472() {
    super(1, new A256471(), t -> Functions.PRIME.z(t));
  }
}
