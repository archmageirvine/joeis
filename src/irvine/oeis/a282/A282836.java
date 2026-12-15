package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282836
 * @author Gregory Morse
 */
public class A282836 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282836() {
    super(6, Directions.KING, true, true, 2, 0, 1);
  }
}
