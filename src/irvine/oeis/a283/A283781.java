package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283781
 * @author Gregory Morse
 */
public class A283781 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283781() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2);
  }
}
