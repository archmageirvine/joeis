package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A301361 T(n,k)=Number of nXk 0..1 arrays with every element equal to 1, 2, 4, 5 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301361 extends KingNeighborTable {

  /** Construct the sequence. */
  public A301361() {
    super(Directions.VERTICAL_ANTIDIAGONAL, true, 1, 2, 4, 5, 6);
  }
}
