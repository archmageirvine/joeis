package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A300881 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 2, 4 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300881 extends KingNeighborTable {

  /** Construct the sequence. */
  public A300881() {
    super(Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 2, 4, 5);
  }
}
