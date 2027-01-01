package irvine.oeis.a269;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a268.A268819;

/**
 * A269157 Indices of zeros in A268819.
 * @author Gregory Morse
 */
public class A269157 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A269157() {
    super(1, 1, new A268819(), 0);
  }
}
