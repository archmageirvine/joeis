package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A305090 Number of n X n 0..1 arrays with every element unequal to 1, 2, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305090 extends ArraySelector {

  /** Construct the sequence. */
  public A305090() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 1, 2, 4, 6, 7), 1, n -> new int[] {n, n});
  }
}
