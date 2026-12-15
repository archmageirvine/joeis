package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283633
 * @author Gregory Morse
 */
public class A283633 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283633() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 2, 0, 1);
  }
}
