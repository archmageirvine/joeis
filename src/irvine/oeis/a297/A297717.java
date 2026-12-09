package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297717 Number of nX5 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 1, 2 or 4 neighboring 1s.
 * @author Gregory Morse
 */
public class A297717 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297717() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, 1, 2, 4);
  }
}
