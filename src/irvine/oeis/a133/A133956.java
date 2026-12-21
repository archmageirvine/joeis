package irvine.oeis.a133;

import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A133956 Complement of A133957.
 * @author Gregory Morse
 */
public class A133956 extends HomePrimeMultiplicity {

  /** Construct the sequence. */
  public A133956() {
    super(n -> n == 1);
  }
}
