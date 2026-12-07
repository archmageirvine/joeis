package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A300599 Number of n X n 0..1 arrays with every element equal to 0, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300599 extends ArraySelector {

  /** Construct the sequence. */
  public A300599() {
    super(1, new KingNeighborTable(Directions.VERTICAL_ANTIDIAGONAL, true, 0, 2, 3, 5), 1, n -> new int[] {n, n});
  }
}
