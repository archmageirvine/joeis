package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145930 Number of n X n binary arrays symmetric about the diagonal and under 90-degree rotation with all ones connected only in a tee 1,1 1,2 1,3 2,2 in any orientation.
 * connected only in a tee 1,1 1,2 1,3 2,2 in any orientation.
 * @author Gregory Morse
 */
public class A145930 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145930() {
    super(1, "111-010", Symmetry.DIHEDRAL);
  }
}
