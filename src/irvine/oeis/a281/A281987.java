package irvine.oeis.a281;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A281987
 * @author Gregory Morse
 */
public class A281987 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A281987() {
    super(7, Directions.KING, false, false, 1, 0, 1, 2, 3, 4);
  }
}
