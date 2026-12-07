package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A316304 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 1, 2, 4, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316304 extends KingNeighborTable {

  /** Construct the sequence. */
  public A316304() {
    super(Directions.KING, false, 0, 1, 2, 4, 6, 8);
  }
}
