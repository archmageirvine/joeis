package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A304427 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 1, 2, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304427 extends KingNeighborTable {

  /** Construct the sequence. */
  public A304427() {
    super(Directions.KING, false, 1, 2, 3, 4, 5);
  }
}
