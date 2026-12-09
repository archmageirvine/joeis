package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297634 Number of nX5 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 0, 2 or 3 neighboring 1s.
 * @author Gregory Morse
 */
public class A297634 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297634() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, 0, 2, 3);
  }
}
