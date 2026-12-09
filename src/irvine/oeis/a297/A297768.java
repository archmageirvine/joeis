package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297768 Number of 7Xn 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 2, 3 or 4 neighboring 1s.
 * @author Gregory Morse
 */
public class A297768 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297768() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, 2, 3, 4);
  }
}
