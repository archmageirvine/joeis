package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A301498 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 3, 4, 5 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301498 extends KingNeighborTable {

  /** Construct the sequence. */
  public A301498() {
    super(Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 3, 4, 5, 6);
  }
}
