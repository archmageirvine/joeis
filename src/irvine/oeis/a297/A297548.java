package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297548 Number of 5Xn 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 2 or 3 neighboring 1s.
 * @author Gregory Morse
 */
public class A297548 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297548() {
    super(5, Directions.VERTICAL_BOTH_DIAGONALS, 2, 3);
  }
}
