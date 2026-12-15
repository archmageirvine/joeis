package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282337
 * @author Gregory Morse
 */
public class A282337 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282337() {
    super(7, Directions.KING, true, true, 1, 0, 1, 2, 3, 4);
  }
}
