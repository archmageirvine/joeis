package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A304767 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 2, 3, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304767 extends KingNeighborTable {

  /** Construct the sequence. */
  public A304767() {
    super(Directions.KING, false, 2, 3, 4, 5, 6);
  }
}
