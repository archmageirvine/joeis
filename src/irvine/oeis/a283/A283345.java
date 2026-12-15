package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283345
 * @author Gregory Morse
 */
public class A283345 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283345() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, true, 1, 0, 1, 2);
  }
}
