package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297807 Number of 7 X n 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 2, 3 or 5 neighboring 1's.
 * @author Gregory Morse
 */
public class A297807 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297807() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, 2, 3, 5);
  }
}
