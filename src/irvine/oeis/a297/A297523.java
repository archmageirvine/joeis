package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297523 Number of 5Xn 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 1 or 3 neighboring 1s.
 * @author Gregory Morse
 */
public class A297523 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297523() {
    super(5, Directions.VERTICAL_BOTH_DIAGONALS, 1, 3);
  }
}
