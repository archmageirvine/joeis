package irvine.oeis.a260;

import irvine.oeis.FilterPositionSequence;

/**
 * A260395 Positions of 0 in the infinite palindromic word at A260394.
 * @author Gregory Morse
 */
public class A260395 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A260395() {
    super(1, 1, new A260394(), 0);
  }
}
