package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A304149
 * @author Gregory Morse
 */
public class A304149 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A304149() {
    super(Directions.KING, false, 1, 2, 3, 6);
  }
}
