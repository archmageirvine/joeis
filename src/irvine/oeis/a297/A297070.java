package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297070 Number of nX5 0..1 arrays with no 1 adjacent to 1 king-move neighboring 1.
 * @author Gregory Morse
 */
public class A297070 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297070() {
    super(5, Directions.KING, 0, 2, 3, 4, 5, 6, 7, 8);
  }
}
