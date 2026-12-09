package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297505 Number of nX7 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 1 or 2 neighboring 1s.
 * @author Gregory Morse
 */
public class A297505 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297505() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, 1, 2);
  }
}
