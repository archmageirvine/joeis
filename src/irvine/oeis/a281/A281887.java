package irvine.oeis.a281;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A281887
 * @author Gregory Morse
 */
public class A281887 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A281887() {
    super(7, Directions.KING, true, false, 1, 0, 1, 2, 3, 4);
  }
}
