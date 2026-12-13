package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A299180 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 2, 3, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299180 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A299180() {
    super(Directions.KING, true, 0, 1, 2, 3, 6, 7);
  }
}
