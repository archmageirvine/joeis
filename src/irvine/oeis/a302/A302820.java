package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A302820 T(n,k) = number of n X k 0..1 arrays with every element equal to 0, 1, 2, 4 or 5 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302820 extends KingNeighborTable {

  /** Construct the sequence. */
  public A302820() {
    super(Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 2, 4, 5);
  }
}
