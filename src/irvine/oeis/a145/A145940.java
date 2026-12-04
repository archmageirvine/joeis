package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145940 Number of n X n binary arrays symmetric about the diagonal and under 90-degree rotation with all ones connected only in a 2 X 2 elbow 1,1 1,2 2,1 in any orientation.
 * connected only in a 2 X 2 elbow 1,1 1,2 2,1 in any orientation.
 * @author Gregory Morse
 */
public class A145940 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145940() {
    super(1, "11-10", Symmetry.DIHEDRAL);
  }
}
