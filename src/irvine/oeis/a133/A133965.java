package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133965 Home primes whose homeliness is greater than 5.
 * @author Gregory Morse
 */
public class A133965 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133965() {
    super(n -> n > 5);
  }
}
