package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145759 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only either three adjacent vertically or three adjacent horizontally.
 * only either three adjacent vertically or three adjacent horizontally.
 * @author Gregory Morse
 */
public class A145759 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145759() {
    super(1, "111", Symmetry.AXES);
  }
}
