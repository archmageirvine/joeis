package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283520
 * @author Gregory Morse
 */
public class A283520 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283520() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2, 3);
  }
}
