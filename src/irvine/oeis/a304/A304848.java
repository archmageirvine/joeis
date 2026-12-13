package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A304848
 * @author Gregory Morse
 */
public class A304848 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A304848() {
    super(Directions.KING, false, 0, 1, 2, 4, 7);
  }
}
