package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297699 Number of 6Xn 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 0, 2 or 4 neighboring 1s.
 * @author Gregory Morse
 */
public class A297699 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297699() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, 0, 2, 4);
  }
}
