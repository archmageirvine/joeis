package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145760 Number of n X n binary arrays symmetric about main diagonal with all ones connected only either three adjacent vertically or three adjacent horizontally.
 * adjacent vertically or three adjacent horizontally.
 * @author Gregory Morse
 */
public class A145760 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145760() {
    super(1, "111", Symmetry.DIAGONAL, true);
  }
}
