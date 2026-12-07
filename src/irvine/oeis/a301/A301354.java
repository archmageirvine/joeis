package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A301354 T(n,k)=Number of nXk 0..1 arrays with every element equal to 1, 2, 3, 5 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301354 extends KingNeighborTable {

  /** Construct the sequence. */
  public A301354() {
    super(Directions.VERTICAL_ANTIDIAGONAL, true, 1, 2, 3, 5, 6);
  }
}
