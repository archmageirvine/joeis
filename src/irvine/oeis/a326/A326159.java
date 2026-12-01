package irvine.oeis.a326;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A326159 Number of n X n 0..1 arrays with every element unequal to 0, 1, 3, 4 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A326159 extends ArraySelector {

  /** Construct the sequence. */
  public A326159() {
    super(1, new KingNeighborTable(Directions.VERTICAL_ANTIDIAGONAL, false, 0, 1, 3, 4, 5), 1, n -> new int[] {n, n});
  }
}
