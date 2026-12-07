package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A317061 Number of nXn 0..1 arrays with every element unequal to 0, 2, 3, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317061 extends ArraySelector {

  /** Construct the sequence. */
  public A317061() {
    super(1, new KingNeighborTable(Directions.KING, false, 0, 2, 3, 4, 5, 6, 8), 1, n -> new int[] {n, n});
  }
}
