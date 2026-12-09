package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297760 Number of n X 6 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 2, 3 or 4 neighboring 1's.
 * @author Gregory Morse
 */
public class A297760 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297760() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, 2, 3, 4);
  }
}
