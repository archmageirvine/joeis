package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A300498 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 2 or 4 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300498 extends KingNeighborTable {

  /** Construct the sequence. */
  public A300498() {
    super(Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 2, 4);
  }
}
