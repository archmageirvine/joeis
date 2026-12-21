package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133957 Form the list of home primes A037274(c) for c composite, and sort into increasing order.
 * @author Gregory Morse
 */
public class A133957 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133957() {
    super(n -> n > 1);
  }
}
