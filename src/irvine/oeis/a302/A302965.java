package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A302965 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 2, 3 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302965 extends KingNeighborTable {

  /** Construct the sequence. */
  public A302965() {
    super(Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 2, 3, 6);
  }
}
