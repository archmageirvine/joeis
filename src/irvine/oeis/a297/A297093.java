package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297093 Number of nX7 0..1 arrays with no 1 adjacent to 3 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A297093 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297093() {
    super(7, Directions.KING, 0, 1, 2, 4, 5, 6, 7, 8);
  }
}
