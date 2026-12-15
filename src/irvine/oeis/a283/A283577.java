package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283577
 * @author Gregory Morse
 */
public class A283577 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283577() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 1, 0, 1);
  }
}
