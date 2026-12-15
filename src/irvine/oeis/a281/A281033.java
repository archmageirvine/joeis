package irvine.oeis.a281;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A281033
 * @author Gregory Morse
 */
public class A281033 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A281033() {
    super(7, Directions.KING, true, false, 1, 0, 1, 2, 3);
  }
}
