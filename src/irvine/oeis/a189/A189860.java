package irvine.oeis.a189;

import irvine.oeis.RookRiderSequence;

/**
 * A189860 Number of ways to place n nonattacking composite pieces rook + rider[3,6] on an n X n chessboard.
 * @author Gregory Morse
 */
public class A189860 extends RookRiderSequence {

  /** Construct the sequence. */
  public A189860() {
    super(3, 6, false);
  }
}
