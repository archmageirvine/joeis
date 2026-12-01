package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A304347 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 1, 2, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304347 extends KingNeighborTable {

  /** Construct the sequence. */
  public A304347() {
    super(Directions.KING, false, 0, 1, 2, 4, 5);
  }
}
