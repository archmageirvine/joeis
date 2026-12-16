package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297071 Number of n X 6 0..1 arrays with no 1 adjacent to 1 king-move neighboring 1.
 * @author Gregory Morse
 */
public class A297071 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297071() {
    super(6, Directions.KING, 0, 2, 3, 4, 5, 6, 7, 8);
  }
}
