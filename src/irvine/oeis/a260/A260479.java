package irvine.oeis.a260;

import irvine.oeis.FilterPositionSequence;

/**
 * A260479 Positions of 0 in the infinite palindromic word at A260455.
 * @author Gregory Morse
 */
public class A260479 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A260479() {
    super(1, 1, new A260455(), 0);
  }
}
