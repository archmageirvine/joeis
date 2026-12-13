package irvine.oeis.a391;

import irvine.oeis.FilterSequence;
import irvine.oeis.a115.A115873;

/**
 * A391731
 * @author Gregory Morse
 */
public class A391731 extends FilterSequence {

  /** Construct the sequence. */
  public A391731() {
    super(1, new A115873(), v -> v.bitCount() != v.bitLength());
  }
}
