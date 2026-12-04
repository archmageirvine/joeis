package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146655 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1100-0100-1111 pattern in any orientation.
 * connected only in a 1100-0100-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146655 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146655() {
    super(1, "1100-0100-1111", Symmetry.DIHEDRAL);
  }
}
