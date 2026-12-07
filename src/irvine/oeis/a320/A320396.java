package irvine.oeis.a320;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A320396 Number of n X n 0..1 arrays with every element unequal to 0, 1, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A320396 extends ArraySelector {

  /** Construct the sequence. */
  public A320396() {
    super(1, new KingNeighborTable(Directions.VERTICAL_ANTIDIAGONAL, false, 0, 1, 2, 3, 5), 1, n -> new int[] {n, n});
  }
}
