package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283724
 * @author Gregory Morse
 */
public class A283724 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283724() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 1, 0, 1, 2);
  }
}
