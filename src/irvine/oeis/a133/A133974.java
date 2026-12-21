package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133974 Home primes whose homeliness is 10.
 * @author Gregory Morse
 */
public class A133974 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133974() {
    super(n -> n == 10);
  }
}
