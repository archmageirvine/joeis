package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283783
 * @author Gregory Morse
 */
public class A283783 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283783() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2);
  }
}
