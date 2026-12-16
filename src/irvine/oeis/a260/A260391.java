package irvine.oeis.a260;

import irvine.oeis.FilterPositionSequence;

/**
 * A260391 Positions of 0 in the infinite palindromic word at A260390.
 * @author Gregory Morse
 */
public class A260391 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A260391() {
    super(1, 1, new A260390(), 0);
  }
}
