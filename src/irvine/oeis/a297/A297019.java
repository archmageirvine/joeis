package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297019 Number of nX7 0..1 arrays with each 1 adjacent to 3, 4 or 6 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A297019 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297019() {
    super(7, Directions.KING, 3, 4, 6);
  }
}
