package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A317230 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 1, 2, 3, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317230 extends KingNeighborTable {

  /** Construct the sequence. */
  public A317230() {
    super(Directions.KING, false, 0, 1, 2, 3, 6, 7, 8);
  }
}
