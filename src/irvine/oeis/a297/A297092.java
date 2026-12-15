package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297092
 * @author Gregory Morse
 */
public class A297092 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297092() {
    super(6, Directions.KING, 0, 1, 2, 4, 5, 6, 7, 8);
  }
}
