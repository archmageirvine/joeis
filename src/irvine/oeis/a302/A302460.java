package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A302460 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 2, 3 or 5 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302460 extends KingNeighborTable {

  /** Construct the sequence. */
  public A302460() {
    super(Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 2, 3, 5);
  }
}
