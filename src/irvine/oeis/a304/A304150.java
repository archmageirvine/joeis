package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A304150 Number of n X n 0..1 arrays with every element unequal to 2, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304150 extends ArraySelector {

  /** Construct the sequence. */
  public A304150() {
    super(1, new KingNeighborTable(Directions.KING, false, 2, 3, 4, 6), 1, n -> new int[] {n, n});
  }
}
