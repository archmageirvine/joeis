package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297504 Number of nX6 0..1 arrays with every 1 horizontally, diagonally or antidiagonally adjacent to 1 or 2 neighboring 1s.
 * @author Gregory Morse
 */
public class A297504 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297504() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, 1, 2);
  }
}
