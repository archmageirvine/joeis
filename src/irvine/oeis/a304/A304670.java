package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A304670 Number of n X n 0..1 arrays with every element unequal to 0, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304670 extends ArraySelector {

  /** Construct the sequence. */
  public A304670() {
    super(1, new KingNeighborTable(Directions.KING, false, 0, 2, 3, 5, 6), 1, n -> new int[] {n, n});
  }
}
