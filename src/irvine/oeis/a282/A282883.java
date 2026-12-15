package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282883
 * @author Gregory Morse
 */
public class A282883 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282883() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, true, 1, 0, 1);
  }
}
