package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A316239 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 1, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316239 extends KingNeighborTable {

  /** Construct the sequence. */
  public A316239() {
    super(Directions.KING, false, 0, 1, 3, 4, 5, 8);
  }
}
