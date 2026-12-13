package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A316552 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 1, 3, 4, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316552 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A316552() {
    super(Directions.KING, false, 0, 1, 3, 4, 7, 8);
  }
}
