package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133972 Home primes whose homeliness is 9.
 * @author Gregory Morse
 */
public class A133972 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133972() {
    super(n -> n == 9);
  }
}
