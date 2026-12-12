package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A316552
 * @author Gregory Morse
 */
public class A316552 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A316552() {
    super(Directions.KING, false, 0, 1, 3, 4, 7, 8);
  }
}
