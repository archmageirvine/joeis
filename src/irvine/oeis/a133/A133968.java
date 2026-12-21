package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133968 Home primes whose homeliness is 7.
 * @author Gregory Morse
 */
public class A133968 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133968() {
    super(n -> n == 7);
  }
}
