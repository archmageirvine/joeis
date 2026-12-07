package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A300966 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 2, 3, 4 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300966 extends KingNeighborTable {

  /** Construct the sequence. */
  public A300966() {
    super(Directions.VERTICAL_ANTIDIAGONAL, true, 0, 2, 3, 4, 6);
  }
}
