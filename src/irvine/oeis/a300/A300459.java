package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A300459 Number of n X n 0..1 arrays with every element equal to 2, 3 or 4 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300459 extends ArraySelector {

  /** Construct the sequence. */
  public A300459() {
    super(1, new KingNeighborTable(Directions.VERTICAL_ANTIDIAGONAL, true, 2, 3, 4), 1, n -> new int[] {n, n});
  }
}
