package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283578
 * @author Gregory Morse
 */
public class A283578 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283578() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 1, 0, 1);
  }
}
