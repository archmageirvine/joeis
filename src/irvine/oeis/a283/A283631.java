package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283631
 * @author Gregory Morse
 */
public class A283631 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283631() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 2, 0, 1);
  }
}
