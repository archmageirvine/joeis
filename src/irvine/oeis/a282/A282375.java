package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282375
 * @author Gregory Morse
 */
public class A282375 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282375() {
    super(6, Directions.KING, true, true, 2, 0, 1, 2, 3, 4);
  }
}
