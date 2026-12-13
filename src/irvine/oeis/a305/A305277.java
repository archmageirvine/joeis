package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A305277 Number of n X n 0..1 arrays with every element unequal to 0, 2, 3, 4 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305277 extends ArraySelector {

  /** Construct the sequence. */
  public A305277() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 2, 3, 4, 8), 1, n -> new int[] {n, n});
  }
}
