package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297400 Number of 7Xn 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 1 neighboring 1.
 * @author Gregory Morse
 */
public class A297400 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297400() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, 1);
  }
}
