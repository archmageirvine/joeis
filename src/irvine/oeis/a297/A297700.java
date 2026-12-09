package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297700 Number of 7Xn 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 0, 2 or 4 neighboring 1s.
 * @author Gregory Morse
 */
public class A297700 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297700() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, 0, 2, 4);
  }
}
