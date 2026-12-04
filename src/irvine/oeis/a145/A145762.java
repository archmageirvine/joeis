package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145762 Number of n X n binary arrays symmetric about the diagonal and under 90-degree rotation with all ones connected only either three adjacent vertically or three adjacent horizontally.
 * connected only either three adjacent vertically or three adjacent horizontally.
 * @author Gregory Morse
 */
public class A145762 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145762() {
    super(1, "111", Symmetry.DIHEDRAL);
  }
}
