package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283385
 * @author Gregory Morse
 */
public class A283385 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283385() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2);
  }
}
