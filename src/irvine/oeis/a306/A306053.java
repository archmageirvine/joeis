package irvine.oeis.a306;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A306053 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 1, 2, 3, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A306053 extends KingNeighborTable {

  /** Construct the sequence. */
  public A306053() {
    super(Directions.KING, false, 0, 1, 2, 3, 6, 7);
  }
}
