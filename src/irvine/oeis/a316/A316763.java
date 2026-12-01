package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A316763 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 2, 3, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316763 extends KingNeighborTable {

  /** Construct the sequence. */
  public A316763() {
    super(Directions.KING, false, 2, 3, 4, 6, 7, 8);
  }
}
