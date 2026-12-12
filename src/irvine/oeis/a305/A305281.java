package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A305281
 * @author Gregory Morse
 */
public class A305281 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A305281() {
    super(Directions.KING, false, 0, 2, 3, 4, 8);
  }
}
