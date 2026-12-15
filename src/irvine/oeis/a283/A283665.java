package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283665
 * @author Gregory Morse
 */
public class A283665 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283665() {
    super(7, Directions.KING, false, false, 2, 0, 1, 2, 3, 4);
  }
}
