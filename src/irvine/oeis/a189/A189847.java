package irvine.oeis.a189;

import irvine.oeis.RookRiderSequence;

/**
 * A189847 Number of ways to place n nonattacking composite pieces rook + semi-rider[5,5] on an n X n chessboard.
 * @author Gregory Morse
 */
public class A189847 extends RookRiderSequence {

  /** Construct the sequence. */
  public A189847() {
    super(5, 5, true);
  }
}
