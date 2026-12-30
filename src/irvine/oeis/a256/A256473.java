package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A256473 Odd primes p for which there are exactly as many primes in the range [prevprime(p)^2, prevprime(p)*p] as there are in the range [prevprime(p)*p, p^2], where prevprime(p) gives the previous prime before prime p.
 * @author Gregory Morse
 */
public class A256473 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A256473() {
    super(1, new A256471(), t -> Functions.PRIME.z(t.add(1)));
  }
}
