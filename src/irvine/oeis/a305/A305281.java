package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A305281 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 2, 3, 4 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305281 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A305281() {
    super(Directions.KING, false, 0, 2, 3, 4, 8);
  }
}
