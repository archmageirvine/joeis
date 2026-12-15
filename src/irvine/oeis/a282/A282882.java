package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282882
 * @author Gregory Morse
 */
public class A282882 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282882() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, true, 1, 0, 1);
  }
}
