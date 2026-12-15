package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282439
 * @author Gregory Morse
 */
public class A282439 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282439() {
    super(6, Directions.KING, true, true, 1, 0, 1, 2, 3);
  }
}
