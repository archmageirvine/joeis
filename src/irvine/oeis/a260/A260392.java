package irvine.oeis.a260;

import irvine.oeis.FilterPositionSequence;

/**
 * A260392 Positions of 1 in the infinite palindromic word at A260390.
 * @author Gregory Morse
 */
public class A260392 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A260392() {
    super(1, 1, new A260390(), 1);
  }
}
