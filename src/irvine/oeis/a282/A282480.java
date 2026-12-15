package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282480
 * @author Gregory Morse
 */
public class A282480 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282480() {
    super(7, Directions.KING, true, true, 2, 0, 1, 2, 3);
  }
}
