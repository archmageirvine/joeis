package irvine.oeis.a306;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A306136 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 2, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A306136 extends KingNeighborTable {

  /** Construct the sequence. */
  public A306136() {
    super(Directions.KING, false, 0, 2, 3, 4, 6, 7);
  }
}
