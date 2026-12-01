package irvine.oeis.a320;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A320364 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 2, 3, 4 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A320364 extends KingNeighborTable {

  /** Construct the sequence. */
  public A320364() {
    super(Directions.VERTICAL_ANTIDIAGONAL, false, 2, 3, 4, 6);
  }
}
