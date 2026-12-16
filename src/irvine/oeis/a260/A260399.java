package irvine.oeis.a260;

import irvine.oeis.FilterPositionSequence;

/**
 * A260399 Positions of 1 in the infinite palindromic word at A260397.
 * @author Gregory Morse
 */
public class A260399 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A260399() {
    super(1, 1, new A260397(), 1);
  }
}
