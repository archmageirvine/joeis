package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A317215 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 2, 3, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317215 extends KingNeighborTable {

  /** Construct the sequence. */
  public A317215() {
    super(Directions.KING, false, 0, 2, 3, 4, 5, 7, 8);
  }
}
