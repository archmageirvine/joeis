package irvine.oeis.a320;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A320358 Number of n X n 0..1 arrays with every element unequal to 2, 3, 4 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A320358 extends ArraySelector {

  /** Construct the sequence. */
  public A320358() {
    super(1, new KingNeighborTable(Directions.VERTICAL_ANTIDIAGONAL, false, 2, 3, 4, 6), 1, n -> new int[] {n, n});
  }
}
