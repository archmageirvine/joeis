package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A318091 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318091 extends KingNeighborTable {

  /** Construct the sequence. */
  public A318091() {
    super(Directions.VERTICAL_ANTIDIAGONAL, false, 0, 2, 3, 5);
  }
}
