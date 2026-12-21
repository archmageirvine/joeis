package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133960 Home primes whose homeliness is 3.
 * @author Gregory Morse
 */
public class A133960 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133960() {
    super(n -> n == 3);
  }
}
