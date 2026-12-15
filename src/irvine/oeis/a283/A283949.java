package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283949
 * @author Gregory Morse
 */
public class A283949 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283949() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 1, 0, 1, 2, 3);
  }
}
