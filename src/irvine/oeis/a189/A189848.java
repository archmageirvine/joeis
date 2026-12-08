package irvine.oeis.a189;

import irvine.oeis.RookRiderSequence;

/**
 * A189848 Number of ways to place n nonattacking composite pieces rook + semi-rider[6,6] on an n X n chessboard.
 * @author Gregory Morse
 */
public class A189848 extends RookRiderSequence {

  /** Construct the sequence. */
  public A189848() {
    super(6, 6, true);
  }
}
