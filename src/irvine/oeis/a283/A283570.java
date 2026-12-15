package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283570
 * @author Gregory Morse
 */
public class A283570 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283570() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 1, 0, 1);
  }
}
