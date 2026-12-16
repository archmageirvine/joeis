package irvine.oeis.a260;

import irvine.oeis.FilterPositionSequence;

/**
 * A260398 Positions of 0 in the infinite palindromic word at A260397.
 * @author Gregory Morse
 */
public class A260398 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A260398() {
    super(1, 1, new A260397(), 0);
  }
}
