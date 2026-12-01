package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A304676 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304676 extends KingNeighborTable {

  /** Construct the sequence. */
  public A304676() {
    super(Directions.KING, false, 0, 2, 3, 5, 6);
  }
}
