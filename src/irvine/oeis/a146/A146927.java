package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146927 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1001-1111-1001 pattern in any orientation.
 * only in a 1001-1111-1001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146927 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146927() {
    super(1, "1001-1111-1001", Symmetry.AXES);
  }
}
