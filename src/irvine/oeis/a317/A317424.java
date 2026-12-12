package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A317424
 * @author Gregory Morse
 */
public class A317424 extends ArraySelector {

  /** Construct the sequence. */
  public A317424() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 1, 3, 5, 6, 7, 8), 1, n -> new int[] {n, n});
  }
}
