package irvine.oeis.a260;

import irvine.oeis.FilterPositionSequence;

/**
 * A260396 Positions of 1 in the infinite palindromic word at A260394.
 * @author Gregory Morse
 */
public class A260396 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A260396() {
    super(1, 1, new A260394(), 1);
  }
}
