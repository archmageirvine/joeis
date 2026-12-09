package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297653 Number of nX7 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 1, 2 or 3 neighboring 1s.
 * @author Gregory Morse
 */
public class A297653 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297653() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, 1, 2, 3);
  }
}
