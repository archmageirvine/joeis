package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A317430 Number of nXn 0..1 arrays with every element unequal to 1, 2, 3, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317430 extends ArraySelector {

  /** Construct the sequence. */
  public A317430() {
    super(1, new KingNeighborTable(Directions.KING, false, 1, 2, 3, 5, 6, 7, 8), 1, n -> new int[] {n, n});
  }
}
