package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A318546 Number of n X n 0..1 arrays with every element unequal to 1, 2, 4 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318546 extends ArraySelector {

  /** Construct the sequence. */
  public A318546() {
    super(1, new KingNeighborTable(Directions.VERTICAL_ANTIDIAGONAL, false, 1, 2, 4, 6), 1, n -> new int[] {n, n});
  }
}
