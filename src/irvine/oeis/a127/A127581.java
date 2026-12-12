package irvine.oeis.a127;

import irvine.oeis.CertifiedProgressionPrime;

/**
 * A127581 Smallest prime of the form k*2^n - 1, for k &gt;= 2.
 * @author Gregory Morse
 */
public class A127581 extends CertifiedProgressionPrime {

  /** Construct the sequence. */
  public A127581() {
    super(0, fixedPower(1, 2), Side.MINUS, 2, 1, true);
  }
}
