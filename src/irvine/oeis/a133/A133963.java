package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133963 Home primes whose homeliness is greater than 4.
 * @author Gregory Morse
 */
public class A133963 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133963() {
    super(n -> n > 4);
  }
}
