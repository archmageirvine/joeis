package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A305176
 * @author Gregory Morse
 */
public class A305176 extends ArraySelector {

  /** Construct the sequence. */
  public A305176() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 1, 2, 5, 6, 7), 1, n -> new int[] {n, n});
  }
}
