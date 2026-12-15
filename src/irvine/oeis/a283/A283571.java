package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283571
 * @author Gregory Morse
 */
public class A283571 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283571() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 1, 0, 1);
  }
}
