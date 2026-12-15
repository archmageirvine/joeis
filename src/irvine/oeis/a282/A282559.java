package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282559
 * @author Gregory Morse
 */
public class A282559 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282559() {
    super(7, Directions.KING, true, true, 1, 0, 1, 2);
  }
}
