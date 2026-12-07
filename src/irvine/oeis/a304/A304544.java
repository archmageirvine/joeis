package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A304544 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 1, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304544 extends KingNeighborTable {

  /** Construct the sequence. */
  public A304544() {
    super(Directions.KING, false, 0, 1, 3, 4, 6);
  }
}
