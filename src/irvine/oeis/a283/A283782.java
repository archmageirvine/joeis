package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283782
 * @author Gregory Morse
 */
public class A283782 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283782() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2);
  }
}
