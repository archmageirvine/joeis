package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A300202
 * @author Gregory Morse
 */
public class A300202 extends ArraySelector {

  /** Construct the sequence. */
  public A300202() {
    super(1, new SparseKingNeighborTable(Directions.KING, true, 0, 1, 2, 3, 4, 5, 6, 8), 1, n -> new int[] {n, n});
  }
}
