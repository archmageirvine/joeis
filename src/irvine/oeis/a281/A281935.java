package irvine.oeis.a281;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A281935
 * @author Gregory Morse
 */
public class A281935 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A281935() {
    super(7, Directions.KING, true, false, 2, 0, 1, 2, 3, 4);
  }
}
