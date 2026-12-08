package irvine.oeis.a189;

import irvine.oeis.RookRiderSequence;

/**
 * A189844 Number of ways to place n nonattacking composite pieces rook + semi-rider[3,3] on an n X n chessboard.
 * @author Gregory Morse
 */
public class A189844 extends RookRiderSequence {

  /** Construct the sequence. */
  public A189844() {
    super(3, 3, true);
  }
}
