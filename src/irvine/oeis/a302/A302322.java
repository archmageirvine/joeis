package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A302322 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 2 or 4 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302322 extends KingNeighborTable {

  /** Construct the sequence. */
  public A302322() {
    super(Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 2, 4);
  }
}
