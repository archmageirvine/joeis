package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A304551 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 2, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304551 extends KingNeighborTable {

  /** Construct the sequence. */
  public A304551() {
    super(Directions.KING, false, 0, 2, 3, 4, 6);
  }
}
