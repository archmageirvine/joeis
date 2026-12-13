package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A305182 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 1, 2, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305182 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A305182() {
    super(Directions.KING, false, 1, 2, 5, 6, 7);
  }
}
