package irvine.oeis.a231;

import irvine.oeis.CertifiedProgressionPrime;

/**
 * A231819 Least positive k such that k*n^2 - 1 is a prime, or 0 if no such k exists.
 * @author Gregory Morse
 */
public class A231819 extends CertifiedProgressionPrime {

  /** Construct the sequence. */
  public A231819() {
    super(1, variablePower(2), Side.MINUS, 1, 1, false);
  }
}
