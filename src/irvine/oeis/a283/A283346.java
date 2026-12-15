package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283346
 * @author Gregory Morse
 */
public class A283346 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283346() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, true, 1, 0, 1, 2);
  }
}
