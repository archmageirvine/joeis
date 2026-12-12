package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A305489
 * @author Gregory Morse
 */
public class A305489 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A305489() {
    super(Directions.KING, false, 1, 2, 3, 6, 8);
  }
}
