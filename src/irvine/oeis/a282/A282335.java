package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282335
 * @author Gregory Morse
 */
public class A282335 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282335() {
    super(5, Directions.KING, true, true, 1, 0, 1, 2, 3, 4);
  }
}
