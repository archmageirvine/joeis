package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A304348 Number of n X n 0..1 arrays with every element unequal to 0, 1, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304348 extends ArraySelector {

  /** Construct the sequence. */
  public A304348() {
    super(1, new KingNeighborTable(Directions.KING, false, 0, 1, 3, 4, 5), 1, n -> new int[] {n, n});
  }
}
