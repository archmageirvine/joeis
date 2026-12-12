package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A316545
 * @author Gregory Morse
 */
public class A316545 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A316545() {
    super(Directions.KING, false, 0, 1, 2, 4, 7, 8);
  }
}
