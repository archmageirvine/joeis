package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A298963 T(n,k)=Number of nXk 0..1 arrays with every element equal to 3, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298963 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A298963() {
    super(Directions.KING, true, 3, 5, 6, 7, 8);
  }
}
