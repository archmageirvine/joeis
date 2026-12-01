package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A317871 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317871 extends KingNeighborTable {

  /** Construct the sequence. */
  public A317871() {
    super(Directions.VERTICAL_ANTIDIAGONAL, false, 2, 3, 5);
  }
}
