package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283723
 * @author Gregory Morse
 */
public class A283723 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283723() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 1, 0, 1, 2);
  }
}
