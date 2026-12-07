package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146804 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 0110-1100-0111 pattern in any orientation.
 * connected only in a 0110-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146804 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146804() {
    super(1, "0110-1100-0111", Symmetry.DIHEDRAL);
  }
}
