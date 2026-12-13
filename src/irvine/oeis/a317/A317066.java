package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A317066 Number of nXn 0..1 arrays with every element unequal to 1, 2, 3, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317066 extends ArraySelector {

  /** Construct the sequence. */
  public A317066() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 1, 2, 3, 4, 5, 6, 8), 1, n -> new int[] {n, n});
  }
}
