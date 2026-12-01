package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A318085 Number of nXn 0..1 arrays with every element unequal to 0, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318085 extends ArraySelector {

  /** Construct the sequence. */
  public A318085() {
    super(1, new KingNeighborTable(Directions.VERTICAL_ANTIDIAGONAL, false, 0, 2, 3, 5), 1, n -> new int[] {n, n});
  }
}
