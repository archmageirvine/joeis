package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145764 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only either three adjacent vertically or three adjacent horizontally.
 * three adjacent vertically or three adjacent horizontally.
 * @author Gregory Morse
 */
public class A145764 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145764() {
    super(1, "111", Symmetry.HALF_TURN, true);
  }
}
