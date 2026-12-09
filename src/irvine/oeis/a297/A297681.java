package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297681 Number of nX7 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 0, 1 or 4 neighboring 1s.
 * @author Gregory Morse
 */
public class A297681 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297681() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, 0, 1, 4);
  }
}
