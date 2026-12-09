package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297549 Number of 6Xn 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 2 or 3 neighboring 1s.
 * @author Gregory Morse
 */
public class A297549 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297549() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, 2, 3);
  }
}
