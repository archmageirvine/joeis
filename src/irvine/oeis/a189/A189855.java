package irvine.oeis.a189;

import irvine.oeis.RookRiderSequence;

/**
 * A189855 Number of ways to place n nonattacking composite pieces rook + rider[2,4] on an n X n chessboard.
 * @author Gregory Morse
 */
public class A189855 extends RookRiderSequence {

  /** Construct the sequence. */
  public A189855() {
    super(2, 4, false);
  }
}
