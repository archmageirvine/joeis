package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A316876 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 1, 2, 3, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316876 extends KingNeighborTable {

  /** Construct the sequence. */
  public A316876() {
    super(Directions.KING, false, 0, 1, 2, 3, 5, 6, 7);
  }
}
