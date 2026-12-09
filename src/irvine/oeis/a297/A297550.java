package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297550 Number of 7Xn 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 2 or 3 neighboring 1s.
 * @author Gregory Morse
 */
public class A297550 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297550() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, 2, 3);
  }
}
