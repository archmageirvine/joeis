package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A301450 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 2, 3, 5 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301450 extends KingNeighborTable {

  /** Construct the sequence. */
  public A301450() {
    super(Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 2, 3, 5, 6);
  }
}
