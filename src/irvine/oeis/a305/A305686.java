package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A305686
 * @author Gregory Morse
 */
public class A305686 extends ArraySelector {

  /** Construct the sequence. */
  public A305686() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 1, 2, 3, 4, 5, 6), 1, n -> new int[] {n, n});
  }
}
