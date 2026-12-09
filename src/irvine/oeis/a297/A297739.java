package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297739 Number of 7 X n 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 2 or 4 neighboring 1's.
 * @author Gregory Morse
 */
public class A297739 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297739() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, 2, 4);
  }
}
