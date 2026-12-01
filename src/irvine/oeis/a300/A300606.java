package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A300606 Number of n X n 0..1 arrays with every element equal to 1, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300606 extends ArraySelector {

  /** Construct the sequence. */
  public A300606() {
    super(1, new KingNeighborTable(Directions.VERTICAL_ANTIDIAGONAL, true, 1, 2, 3, 5), 1, n -> new int[] {n, n});
  }
}
