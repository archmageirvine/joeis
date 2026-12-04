package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145862 Number of n X n binary arrays symmetric about the diagonal and under 90-degree rotation with all ones connected only in two by two blocks.
 * connected only in two by two blocks.
 * @author Gregory Morse
 */
public class A145862 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145862() {
    super(1, "11-11", Symmetry.DIHEDRAL);
  }
}
