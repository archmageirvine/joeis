package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133959 Home primes whose homeliness is greater than 2.
 * @author Gregory Morse
 */
public class A133959 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133959() {
    super(n -> n > 2);
  }
}
