package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A317889 Number of nXn 0..1 arrays with every element unequal to 2, 3 or 4 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317889 extends ArraySelector {

  /** Construct the sequence. */
  public A317889() {
    super(1, new KingNeighborTable(Directions.VERTICAL_ANTIDIAGONAL, false, 2, 3, 4), 1, n -> new int[] {n, n});
  }
}
