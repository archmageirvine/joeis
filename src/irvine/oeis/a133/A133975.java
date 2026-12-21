package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133975 Home primes whose homeliness is greater than 10.
 * @author Gregory Morse
 */
public class A133975 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133975() {
    super(n -> n > 10);
  }
}
