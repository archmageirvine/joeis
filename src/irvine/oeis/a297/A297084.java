package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297084 Number of nX7 0..1 arrays with no 1 adjacent to 2 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A297084 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297084() {
    super(7, Directions.KING, 0, 1, 3, 4, 5, 6, 7, 8);
  }
}
