package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297680 Number of nX6 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 0, 1 or 4 neighboring 1s.
 * @author Gregory Morse
 */
public class A297680 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297680() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, 0, 1, 4);
  }
}
