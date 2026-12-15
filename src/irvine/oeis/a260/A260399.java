package irvine.oeis.a260;

import irvine.oeis.FilterPositionSequence;

/**
 * A260399
 * @author Gregory Morse
 */
public class A260399 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A260399() {
    super(1, 1, new A260397(), 1);
  }
}
