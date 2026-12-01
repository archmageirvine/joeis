package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A316757 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 1, 2, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316757 extends KingNeighborTable {

  /** Construct the sequence. */
  public A316757() {
    super(Directions.KING, false, 1, 2, 4, 6, 7, 8);
  }
}
