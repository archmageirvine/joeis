package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145969 Number of n X n binary arrays symmetric about the diagonal and under 90-degree rotation with all ones connected only in a 1 X 5 or 5 X 1 block.
 * connected only in a 1 X 5 or 5 X 1 block.
 * @author Gregory Morse
 */
public class A145969 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145969() {
    super(1, "11111", Symmetry.DIHEDRAL);
  }
}
