package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283521
 * @author Gregory Morse
 */
public class A283521 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283521() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2, 3);
  }
}
