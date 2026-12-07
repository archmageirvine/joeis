package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145763 Number of n X n binary arrays symmetric under 90-degree rotation with all ones connected only either three adjacent vertically or three adjacent horizontally.
 * three adjacent vertically or three adjacent horizontally.
 * @author Gregory Morse
 */
public class A145763 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145763() {
    super(1, "111", Symmetry.QUARTER_TURN);
  }
}
