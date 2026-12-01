package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A304697 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 1, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304697 extends KingNeighborTable {

  /** Construct the sequence. */
  public A304697() {
    super(Directions.KING, false, 1, 2, 3, 5, 6);
  }
}
