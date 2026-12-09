package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297761 Number of nX7 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 2, 3 or 4 neighboring 1s.
 * @author Gregory Morse
 */
public class A297761 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297761() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, 2, 3, 4);
  }
}
