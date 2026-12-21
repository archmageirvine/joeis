package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133970 Home primes whose homeliness is 8.
 * @author Gregory Morse
 */
public class A133970 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133970() {
    super(n -> n == 8);
  }
}
