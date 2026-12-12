package irvine.oeis.a270;

import irvine.oeis.CertifiedProgressionPrime;

/**
 * A270927 Smallest k such that k*n^m + 1 is prime, case m=4.
 * @author Gregory Morse
 */
public class A270927 extends CertifiedProgressionPrime {

  /** Construct the sequence. */
  public A270927() {
    super(1, variablePower(4), Side.PLUS, 1, 1, false);
  }
}
