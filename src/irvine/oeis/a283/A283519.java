package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283519
 * @author Gregory Morse
 */
public class A283519 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283519() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2, 3);
  }
}
