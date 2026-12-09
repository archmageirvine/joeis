package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297660 Number of 7 X n 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 1, 2 or 3 neighboring 1's.
 * @author Gregory Morse
 */
public class A297660 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297660() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, 1, 2, 3);
  }
}
