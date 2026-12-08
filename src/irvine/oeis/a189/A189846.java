package irvine.oeis.a189;

import irvine.oeis.RookRiderSequence;

/**
 * A189846 Number of ways to place n nonattacking composite pieces rook + semi-rider[4,4] on an n X n chessboard.
 * @author Gregory Morse
 */
public class A189846 extends RookRiderSequence {

  /** Construct the sequence. */
  public A189846() {
    super(4, 4, true);
  }
}
