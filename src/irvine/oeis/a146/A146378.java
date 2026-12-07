package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146378 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 0100-1111-0100 pattern in any orientation.
 * connected only in a 0100-1111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146378 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146378() {
    super(1, "0100-1111-0100", Symmetry.DIHEDRAL);
  }
}
