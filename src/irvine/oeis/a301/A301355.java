package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A301355 Number of n X n 0..1 arrays with every element equal to 1, 2, 4, 5 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301355 extends ArraySelector {

  /** Construct the sequence. */
  public A301355() {
    super(1, new KingNeighborTable(Directions.VERTICAL_ANTIDIAGONAL, true, 1, 2, 4, 5, 6), 1, n -> new int[] {n, n});
  }
}
