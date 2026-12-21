package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133962 Home primes whose homeliness is 4.
 * @author Gregory Morse
 */
public class A133962 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133962() {
    super(n -> n == 4);
  }
}
