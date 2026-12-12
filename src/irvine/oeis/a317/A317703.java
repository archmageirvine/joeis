package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A317703
 * @author Gregory Morse
 */
public class A317703 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A317703() {
    super(Directions.KING, false, 0, 2, 3, 4, 5, 6, 7, 8);
  }
}
