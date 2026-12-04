package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146020 Number of n X n binary arrays symmetric about the diagonal and under 90-degree rotation with all ones connected only in a 2 X 4 el 1,1 1,2 1,3 1,4 2,4 with any orientation.
 * connected only in a 2 X 4 el 1,1 1,2 1,3 1,4 2,4 with any orientation.
 * @author Gregory Morse
 */
public class A146020 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146020() {
    super(1, "1111-0001", Symmetry.DIHEDRAL);
  }
}
