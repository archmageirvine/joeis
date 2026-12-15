package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283947
 * @author Gregory Morse
 */
public class A283947 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283947() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 1, 0, 1, 2, 3);
  }
}
