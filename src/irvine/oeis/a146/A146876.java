package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146876 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1110-0100-0111 pattern in any orientation.
 * connected only in a 1110-0100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146876 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146876() {
    super(1, "1110-0100-0111", Symmetry.DIHEDRAL);
  }
}
