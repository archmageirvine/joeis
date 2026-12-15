package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283954
 * @author Gregory Morse
 */
public class A283954 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283954() {
    super(5, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 1, 0, 1, 2, 3);
  }
}
