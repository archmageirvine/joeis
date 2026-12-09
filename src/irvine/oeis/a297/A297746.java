package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297746 Number of nX5 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 1, 3 or 4 neighboring 1s.
 * @author Gregory Morse
 */
public class A297746 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297746() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, 1, 3, 4);
  }
}
