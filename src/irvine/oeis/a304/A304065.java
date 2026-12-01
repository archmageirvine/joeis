package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A304065 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 2, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304065 extends KingNeighborTable {

  /** Construct the sequence. */
  public A304065() {
    super(Directions.KING, false, 2, 3, 4, 5);
  }
}
