package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133961 Home primes whose homeliness is greater than 3.
 * @author Gregory Morse
 */
public class A133961 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133961() {
    super(n -> n > 3);
  }
}
