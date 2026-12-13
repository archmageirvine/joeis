package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A305483 Number of nXn 0..1 arrays with every element unequal to 1, 2, 3, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305483 extends ArraySelector {

  /** Construct the sequence. */
  public A305483() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 1, 2, 3, 6, 8), 1, n -> new int[] {n, n});
  }
}
