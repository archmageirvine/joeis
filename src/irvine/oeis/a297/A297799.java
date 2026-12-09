package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297799 Number of n X 5 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 2, 3 or 5 neighboring 1's.
 * @author Gregory Morse
 */
public class A297799 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297799() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, 2, 3, 5);
  }
}
