package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A303513 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 2, 4, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303513 extends KingNeighborTable {

  /** Construct the sequence. */
  public A303513() {
    super(Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 2, 4, 5, 6);
  }
}
