package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145863 Number of n X n binary arrays symmetric under 90-degree rotation with all ones connected only in two by two blocks.
 * two blocks.
 * @author Gregory Morse
 */
public class A145863 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145863() {
    super(1, "11-11", Symmetry.QUARTER_TURN);
  }
}
