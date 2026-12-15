package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282590
 * @author Gregory Morse
 */
public class A282590 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282590() {
    super(5, Directions.KING, true, true, 2, 0, 1, 2);
  }
}
