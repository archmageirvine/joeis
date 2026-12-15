package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283382
 * @author Gregory Morse
 */
public class A283382 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283382() {
    super(4, Directions.VERTICAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2);
  }
}
