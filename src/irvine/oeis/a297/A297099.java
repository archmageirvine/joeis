package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297099
 * @author Gregory Morse
 */
public class A297099 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297099() {
    super(5, Directions.KING, 0, 1, 2, 3, 5, 6, 7, 8);
  }
}
