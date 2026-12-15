package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297101
 * @author Gregory Morse
 */
public class A297101 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297101() {
    super(7, Directions.KING, 0, 1, 2, 3, 5, 6, 7, 8);
  }
}
