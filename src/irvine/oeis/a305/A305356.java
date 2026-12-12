package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A305356
 * @author Gregory Morse
 */
public class A305356 extends ArraySelector {

  /** Construct the sequence. */
  public A305356() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 2, 3, 5, 8), 1, n -> new int[] {n, n});
  }
}
