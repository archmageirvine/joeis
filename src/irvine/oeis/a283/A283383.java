package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283383
 * @author Gregory Morse
 */
public class A283383 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283383() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2);
  }
}
