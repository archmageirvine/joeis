package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283789
 * @author Gregory Morse
 */
public class A283789 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283789() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 2, 0, 1, 2);
  }
}
