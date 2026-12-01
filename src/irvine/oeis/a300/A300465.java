package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A300465 T(n,k)=Number of nXk 0..1 arrays with every element equal to 2, 3 or 4 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300465 extends KingNeighborTable {

  /** Construct the sequence. */
  public A300465() {
    super(Directions.VERTICAL_ANTIDIAGONAL, true, 2, 3, 4);
  }
}
