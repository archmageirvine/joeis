package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297753 Number of 5Xn 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 1, 3 or 4 neighboring 1s.
 * @author Gregory Morse
 */
public class A297753 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297753() {
    super(5, Directions.VERTICAL_BOTH_DIAGONALS, 1, 3, 4);
  }
}
