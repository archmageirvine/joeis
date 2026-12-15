package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282966
 * @author Gregory Morse
 */
public class A282966 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282966() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, true, 2, 0, 1);
  }
}
