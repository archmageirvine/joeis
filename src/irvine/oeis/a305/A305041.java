package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A305041
 * @author Gregory Morse
 */
public class A305041 extends ArraySelector {

  /** Construct the sequence. */
  public A305041() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 2, 3, 6, 7), 1, n -> new int[] {n, n});
  }
}
