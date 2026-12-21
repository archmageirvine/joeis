package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133964 Home primes whose homeliness is 5.
 * @author Gregory Morse
 */
public class A133964 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133964() {
    super(n -> n == 5);
  }
}
