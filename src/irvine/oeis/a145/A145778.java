package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145778 Number of n X n binary arrays symmetric about the diagonal and under 90-degree rotation with all ones connected only either two adjacent vertically or two adjacent horizontally.
 * connected only either two adjacent vertically or two adjacent horizontally.
 * @author Gregory Morse
 */
public class A145778 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145778() {
    super(1, "11", Symmetry.DIHEDRAL);
  }
}
