package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133976 Home primes whose homeliness is 11.
 * @author Gregory Morse
 */
public class A133976 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133976() {
    super(n -> n == 11);
  }
}
