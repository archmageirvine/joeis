package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133969 Home primes whose homeliness is greater than 7.
 * @author Gregory Morse
 */
public class A133969 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133969() {
    super(n -> n > 7);
  }
}
