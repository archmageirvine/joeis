package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A316731 Number of nXn 0..1 arrays with every element unequal to 0, 2, 3, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316731 extends ArraySelector {

  /** Construct the sequence. */
  public A316731() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 2, 3, 6, 7, 8), 1, n -> new int[] {n, n});
  }
}
