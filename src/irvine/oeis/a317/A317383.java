package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A317383
 * @author Gregory Morse
 */
public class A317383 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A317383() {
    super(Directions.KING, false, 0, 1, 2, 5, 6, 7, 8);
  }
}
