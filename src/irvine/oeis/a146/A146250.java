package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146250 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 110-111-011 pattern in any orientation.
 * only in a 110-111-011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146250 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146250() {
    super(1, "110-111-011", Symmetry.AXES);
  }
}
