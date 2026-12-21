package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133967 Home primes whose homeliness is greater than 6.
 * @author Gregory Morse
 */
public class A133967 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133967() {
    super(n -> n > 6);
  }
}
