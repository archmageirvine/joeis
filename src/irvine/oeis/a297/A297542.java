package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297542 Number of nX6 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 2 or 3 neighboring 1s.
 * @author Gregory Morse
 */
public class A297542 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297542() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, 2, 3);
  }
}
