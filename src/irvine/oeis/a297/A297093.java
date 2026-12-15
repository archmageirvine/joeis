package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297093
 * @author Gregory Morse
 */
public class A297093 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297093() {
    super(7, Directions.KING, 0, 1, 2, 4, 5, 6, 7, 8);
  }
}
