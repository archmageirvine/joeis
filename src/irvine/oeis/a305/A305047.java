package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A305047 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 2, 3, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305047 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A305047() {
    super(Directions.KING, false, 0, 2, 3, 6, 7);
  }
}
