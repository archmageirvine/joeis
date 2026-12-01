package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A300506 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 3 or 4 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300506 extends KingNeighborTable {

  /** Construct the sequence. */
  public A300506() {
    super(Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 3, 4);
  }
}
