package irvine.oeis.a189;

import irvine.oeis.RookRiderSequence;

/**
 * A189857 Number of ways to place n nonattacking composite pieces rook + rider[2,6] on an n X n chessboard.
 * @author Gregory Morse
 */
public class A189857 extends RookRiderSequence {

  /** Construct the sequence. */
  public A189857() {
    super(2, 6, false);
  }
}
