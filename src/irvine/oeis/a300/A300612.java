package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A300612 T(n,k)=Number of nXk 0..1 arrays with every element equal to 1, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300612 extends KingNeighborTable {

  /** Construct the sequence. */
  public A300612() {
    super(Directions.VERTICAL_ANTIDIAGONAL, true, 1, 2, 3, 5);
  }
}
