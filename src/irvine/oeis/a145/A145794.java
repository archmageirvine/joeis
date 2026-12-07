package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145794 Number of n X n binary arrays symmetric about the diagonal and under 90-degree rotation with all ones connected only either four adjacent vertically or four adjacent horizontally.
 * connected only either four adjacent vertically or four adjacent horizontally.
 * @author Gregory Morse
 */
public class A145794 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145794() {
    super(1, "1111", Symmetry.DIHEDRAL);
  }
}
