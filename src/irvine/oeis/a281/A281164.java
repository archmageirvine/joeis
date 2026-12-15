package irvine.oeis.a281;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A281164
 * @author Gregory Morse
 */
public class A281164 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A281164() {
    super(7, Directions.KING, true, false, 2, 0, 1, 2, 3);
  }
}
