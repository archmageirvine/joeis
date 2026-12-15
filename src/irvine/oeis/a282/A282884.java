package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282884
 * @author Gregory Morse
 */
public class A282884 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282884() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, true, 1, 0, 1);
  }
}
