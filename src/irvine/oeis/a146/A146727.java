package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146727 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1101-0111 pattern in any orientation.
 * connected only in a 1101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146727 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146727() {
    super(1, "1101-0111", Symmetry.DIHEDRAL);
  }
}
