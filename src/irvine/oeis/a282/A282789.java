package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282789
 * @author Gregory Morse
 */
public class A282789 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282789() {
    super(6, Directions.KING, true, true, 1, 0, 1);
  }
}
