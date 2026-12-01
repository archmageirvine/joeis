package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A303624 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 2, 3, 4, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303624 extends KingNeighborTable {

  /** Construct the sequence. */
  public A303624() {
    super(Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 2, 3, 4, 5, 6);
  }
}
