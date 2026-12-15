package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282968
 * @author Gregory Morse
 */
public class A282968 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282968() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, true, 2, 0, 1);
  }
}
