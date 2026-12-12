package irvine.oeis.a238;

import irvine.oeis.CertifiedProgressionPrime;

/**
 * A238847 Smallest k such that k*n^3 + 1 is prime.
 * @author Gregory Morse
 */
public class A238847 extends CertifiedProgressionPrime {

  /** Construct the sequence. */
  public A238847() {
    super(1, variablePower(3), Side.PLUS, 1, 1, false);
  }
}
