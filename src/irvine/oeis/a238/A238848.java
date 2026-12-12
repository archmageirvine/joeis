package irvine.oeis.a238;

import irvine.oeis.CertifiedProgressionPrime;

/**
 * A238848 Smallest k such that k*n^3 - 1 is prime.
 * @author Gregory Morse
 */
public class A238848 extends CertifiedProgressionPrime {

  /** Construct the sequence. */
  public A238848() {
    super(1, variablePower(3), Side.MINUS, 1, 1, false);
  }
}
