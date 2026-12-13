package irvine.oeis.a391;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a115.A115873;

/**
 * A391730 Numbers k such that A115873(k) is not of the form 2^e - 1.
 * @author Gregory Morse
 */
public class A391730 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A391730() {
    super(1, 1, new A115873(), v -> v.bitCount() != v.bitLength());
  }
}
