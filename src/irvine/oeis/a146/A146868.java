package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146868 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1101-1111 pattern in any orientation.
 * connected only in a 1101-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146868 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146868() {
    super(1, "1101-1111", Symmetry.DIHEDRAL);
  }
}
