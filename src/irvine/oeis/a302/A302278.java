package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A302278 T(n,k) = number of n X k 0..1 arrays with every element equal to 1, 2 or 4 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302278 extends KingNeighborTable {

  /** Construct the sequence. */
  public A302278() {
    super(Directions.DIAGONAL_ANTIDIAGONAL, true, 1, 2, 4);
  }
}
