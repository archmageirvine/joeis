package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A316733
 * @author Gregory Morse
 */
public class A316733 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A316733() {
    super(Directions.KING, false, 0, 2, 3, 6, 7, 8);
  }
}
