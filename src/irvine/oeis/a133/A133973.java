package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133973 Home primes whose homeliness is greater than 9.
 * @author Gregory Morse
 */
public class A133973 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133973() {
    super(n -> n > 9);
  }
}
