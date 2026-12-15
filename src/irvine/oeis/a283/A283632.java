package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283632
 * @author Gregory Morse
 */
public class A283632 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283632() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 2, 0, 1);
  }
}
