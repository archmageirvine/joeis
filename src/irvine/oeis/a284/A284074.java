package irvine.oeis.a284;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A284074
 * @author Gregory Morse
 */
public class A284074 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A284074() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2, 3);
  }
}
