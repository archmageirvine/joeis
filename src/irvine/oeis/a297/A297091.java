package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297091 Number of nX5 0..1 arrays with no 1 adjacent to 3 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A297091 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297091() {
    super(5, Directions.KING, 0, 1, 2, 4, 5, 6, 7, 8);
  }
}
