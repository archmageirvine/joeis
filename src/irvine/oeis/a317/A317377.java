package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A317377
 * @author Gregory Morse
 */
public class A317377 extends ArraySelector {

  /** Construct the sequence. */
  public A317377() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 1, 2, 5, 6, 7, 8), 1, n -> new int[] {n, n});
  }
}
