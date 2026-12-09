package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297652 Number of nX6 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 1, 2 or 3 neighboring 1s.
 * @author Gregory Morse
 */
public class A297652 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297652() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, 1, 2, 3);
  }
}
