package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133966 Home primes whose homeliness is 6.
 * @author Gregory Morse
 */
public class A133966 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133966() {
    super(n -> n == 6);
  }
}
