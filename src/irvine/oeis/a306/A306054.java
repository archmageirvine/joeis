package irvine.oeis.a306;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A306054 Number of n X n 0..1 arrays with every element unequal to 0, 1, 2, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A306054 extends ArraySelector {

  /** Construct the sequence. */
  public A306054() {
    super(1, new KingNeighborTable(Directions.KING, false, 0, 1, 2, 4, 6, 7), 1, n -> new int[] {n, n});
  }
}
