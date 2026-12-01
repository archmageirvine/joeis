package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A303254 T(n,k) = Number of n X k 0..1 arrays with every element equal to 1, 2, 3, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303254 extends KingNeighborTable {

  /** Construct the sequence. */
  public A303254() {
    super(Directions.DIAGONAL_ANTIDIAGONAL, true, 1, 2, 3, 5, 6);
  }
}
