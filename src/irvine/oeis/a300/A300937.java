package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A300937 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 2, 4 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300937 extends KingNeighborTable {

  /** Construct the sequence. */
  public A300937() {
    super(Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 2, 4, 6);
  }
}
