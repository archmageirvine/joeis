package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282374
 * @author Gregory Morse
 */
public class A282374 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282374() {
    super(5, Directions.KING, true, true, 2, 0, 1, 2, 3, 4);
  }
}
