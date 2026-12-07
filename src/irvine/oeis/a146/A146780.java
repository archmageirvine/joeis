package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146780 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 0010-1010-1111 pattern in any orientation.
 * connected only in a 0010-1010-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146780 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146780() {
    super(1, "0010-1010-1111", Symmetry.DIHEDRAL);
  }
}
