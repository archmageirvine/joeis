package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297100 Number of nX6 0..1 arrays with no 1 adjacent to 4 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A297100 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297100() {
    super(6, Directions.KING, 0, 1, 2, 3, 5, 6, 7, 8);
  }
}
