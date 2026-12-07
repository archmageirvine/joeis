package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145957 Number of n X n binary arrays symmetric about the diagonal and under 90-degree rotation with all ones connected only in a zee 1,1 1,2 2,2 2,3 in any orientation.
 * connected only in a zee 1,1 1,2 2,2 2,3 in any orientation.
 * @author Gregory Morse
 */
public class A145957 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145957() {
    super(1, "110-011", Symmetry.DIHEDRAL);
  }
}
