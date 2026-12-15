package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283725
 * @author Gregory Morse
 */
public class A283725 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283725() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 1, 0, 1, 2);
  }
}
