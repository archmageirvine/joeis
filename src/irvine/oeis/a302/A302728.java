package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A302728 T(n,k)=Number of nXk 0..1 arrays with every element equal to 1, 2, 4 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302728 extends KingNeighborTable {

  /** Construct the sequence. */
  public A302728() {
    super(Directions.DIAGONAL_ANTIDIAGONAL, true, 1, 2, 4, 6);
  }
}
