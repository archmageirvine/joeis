package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282376
 * @author Gregory Morse
 */
public class A282376 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282376() {
    super(7, Directions.KING, true, true, 2, 0, 1, 2, 3, 4);
  }
}
