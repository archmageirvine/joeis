package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A302889 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 2, 3, 4 or 5 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302889 extends KingNeighborTable {

  /** Construct the sequence. */
  public A302889() {
    super(Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 2, 3, 4, 5);
  }
}
