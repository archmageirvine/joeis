package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282440
 * @author Gregory Morse
 */
public class A282440 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282440() {
    super(7, Directions.KING, true, true, 1, 0, 1, 2, 3);
  }
}
