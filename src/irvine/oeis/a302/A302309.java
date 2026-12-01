package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A302309 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 3 or 4 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302309 extends KingNeighborTable {

  /** Construct the sequence. */
  public A302309() {
    super(Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 3, 4);
  }
}
