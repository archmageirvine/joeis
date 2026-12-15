package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282790
 * @author Gregory Morse
 */
public class A282790 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282790() {
    super(7, Directions.KING, true, true, 1, 0, 1);
  }
}
