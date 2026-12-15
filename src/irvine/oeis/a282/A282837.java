package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282837
 * @author Gregory Morse
 */
public class A282837 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282837() {
    super(7, Directions.KING, true, true, 2, 0, 1);
  }
}
