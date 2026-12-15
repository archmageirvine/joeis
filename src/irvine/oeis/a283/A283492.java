package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283492
 * @author Gregory Morse
 */
public class A283492 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283492() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, true, 1, 0, 1, 2, 3);
  }
}
