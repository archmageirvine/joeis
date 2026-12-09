package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297594 Number of nX7 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 1 or 5 neighboring 1s.
 * @author Gregory Morse
 */
public class A297594 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297594() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, 1, 5);
  }
}
