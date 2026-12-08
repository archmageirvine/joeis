package irvine.oeis.a347;

import irvine.oeis.FilterPositionSequence;

/**
 * A347394 Positions of 4's in A347381.
 * @author Gregory Morse
 */
public class A347394 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A347394() {
    super(1, 1, new A347381(), 4);
  }
}
