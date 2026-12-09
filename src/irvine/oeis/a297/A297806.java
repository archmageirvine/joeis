package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297806 Number of 6Xn 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 2, 3 or 5 neighboring 1s.
 * @author Gregory Morse
 */
public class A297806 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297806() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, 2, 3, 5);
  }
}
