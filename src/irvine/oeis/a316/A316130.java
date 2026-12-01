package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A316130 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 1, 2, 3, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316130 extends KingNeighborTable {

  /** Construct the sequence. */
  public A316130() {
    super(Directions.KING, false, 1, 2, 3, 5, 6, 7);
  }
}
