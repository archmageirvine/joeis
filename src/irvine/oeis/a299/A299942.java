package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A299942 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 2, 3, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299942 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A299942() {
    super(Directions.KING, true, 0, 1, 2, 3, 6, 7, 8);
  }
}
