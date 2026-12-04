package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146158 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only either as two by three or three by two blocks.
 * two by three or three by two blocks.
 * @author Gregory Morse
 */
public class A146158 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146158() {
    super(1, "111-111", Symmetry.QUARTER_TURN);
  }
}
