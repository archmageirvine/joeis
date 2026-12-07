package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146176 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 110-100-111 pattern in any orientation.
 * connected only in a 110-100-111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146176 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146176() {
    super(1, "110-100-111", Symmetry.DIHEDRAL);
  }
}
