package irvine.oeis.a089;

import irvine.oeis.a055.A055120;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A089740 Primes which are digital complements (A055120) of primes.
 * @author Gregory Morse
 */
public class A089740 extends PrimeFilterSequence {

  private static final A055120 COMPLEMENT = new A055120();

  /** Construct the sequence. */
  public A089740() {
    super(1, p -> COMPLEMENT.a(p).isProbablePrime());
  }
}
