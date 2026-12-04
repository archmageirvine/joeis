package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146820 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1000-1110-0111 pattern in any orientation.
 * connected only in a 1000-1110-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146820 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146820() {
    super(1, "1000-1110-0111", Symmetry.DIHEDRAL);
  }
}
