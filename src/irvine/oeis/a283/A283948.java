package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283948
 * @author Gregory Morse
 */
public class A283948 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283948() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 1, 0, 1, 2, 3);
  }
}
