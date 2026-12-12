package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297018 Number of n X 6 0..1 arrays with each 1 adjacent to 3, 4 or 6 king-move neighboring 1's.
 * @author Gregory Morse
 */
public class A297018 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297018() {
    super(6, Directions.KING, 3, 4, 6);
  }
}
