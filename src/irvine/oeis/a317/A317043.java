package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A317043 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 1, 3, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317043 extends KingNeighborTable {

  /** Construct the sequence. */
  public A317043() {
    super(Directions.KING, false, 0, 1, 3, 4, 5, 6, 8);
  }
}
