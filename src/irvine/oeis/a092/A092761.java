package irvine.oeis.a092;

import irvine.oeis.prime.PrimeProductSearch;

/**
 * A092761 Primes of the form prime(n)*prime(n+1) - 4.
 * @author Gregory Morse
 */
public class A092761 extends PrimeProductSearch {

  /** Construct the sequence. */
  public A092761() {
    super(Mode.PRIME_SUBTRACT_FOUR);
  }
}
