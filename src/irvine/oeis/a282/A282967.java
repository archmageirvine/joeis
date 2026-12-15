package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282967
 * @author Gregory Morse
 */
public class A282967 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282967() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, true, 2, 0, 1);
  }
}
