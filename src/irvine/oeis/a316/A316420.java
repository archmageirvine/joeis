package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A316420
 * @author Gregory Morse
 */
public class A316420 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A316420() {
    super(Directions.KING, false, 0, 1, 2, 5, 6, 8);
  }
}
