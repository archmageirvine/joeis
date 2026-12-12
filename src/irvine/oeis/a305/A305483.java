package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A305483
 * @author Gregory Morse
 */
public class A305483 extends ArraySelector {

  /** Construct the sequence. */
  public A305483() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 1, 2, 3, 6, 8), 1, n -> new int[] {n, n});
  }
}
