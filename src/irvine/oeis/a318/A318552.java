package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A318552 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 1, 2, 4 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318552 extends KingNeighborTable {

  /** Construct the sequence. */
  public A318552() {
    super(Directions.VERTICAL_ANTIDIAGONAL, false, 1, 2, 4, 6);
  }
}
