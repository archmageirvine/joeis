package irvine.oeis.a320;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A320409 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 1, 2, 4 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A320409 extends KingNeighborTable {

  /** Construct the sequence. */
  public A320409() {
    super(Directions.VERTICAL_ANTIDIAGONAL, false, 0, 1, 2, 4, 5);
  }
}
