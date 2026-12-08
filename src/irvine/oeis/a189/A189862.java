package irvine.oeis.a189;

import irvine.oeis.RookRiderSequence;

/**
 * A189862 Number of ways to place n nonattacking composite pieces rook + rider[4,6] on an n X n chessboard.
 * @author Gregory Morse
 */
public class A189862 extends RookRiderSequence {

  /** Construct the sequence. */
  public A189862() {
    super(4, 6, false);
  }
}
