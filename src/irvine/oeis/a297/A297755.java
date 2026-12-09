package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297755 Number of 7Xn 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 1, 3 or 4 neighboring 1s.
 * @author Gregory Morse
 */
public class A297755 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297755() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, 1, 3, 4);
  }
}
