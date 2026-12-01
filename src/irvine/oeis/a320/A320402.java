package irvine.oeis.a320;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A320402 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 1, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A320402 extends KingNeighborTable {

  /** Construct the sequence. */
  public A320402() {
    super(Directions.VERTICAL_ANTIDIAGONAL, false, 0, 1, 2, 3, 5);
  }
}
