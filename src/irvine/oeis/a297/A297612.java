package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297612 Number of 6Xn 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 0, 1 or 3 neighboring 1s.
 * @author Gregory Morse
 */
public class A297612 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297612() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, 0, 1, 3);
  }
}
