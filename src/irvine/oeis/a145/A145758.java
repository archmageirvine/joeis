package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145758 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only either three adjacent vertically or three adjacent horizontally.
 * three adjacent vertically or three adjacent horizontally.
 * @author Gregory Morse
 */
public class A145758 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145758() {
    super(1, "111", Symmetry.HORIZONTAL);
  }
}
