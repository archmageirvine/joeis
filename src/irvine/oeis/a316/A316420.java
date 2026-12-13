package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A316420 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 1, 2, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316420 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A316420() {
    super(Directions.KING, false, 0, 1, 2, 5, 6, 8);
  }
}
