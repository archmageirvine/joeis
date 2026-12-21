package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133971 Home primes whose homeliness is greater than 8.
 * @author Gregory Morse
 */
public class A133971 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133971() {
    super(n -> n > 8);
  }
}
