package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297732 Number of nX7 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 2 or 4 neighboring 1s.
 * @author Gregory Morse
 */
public class A297732 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297732() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, 2, 4);
  }
}
