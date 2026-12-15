package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297083
 * @author Gregory Morse
 */
public class A297083 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297083() {
    super(6, Directions.KING, 0, 1, 3, 4, 5, 6, 7, 8);
  }
}
