package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A316815 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 1, 2, 3, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316815 extends KingNeighborTable {

  /** Construct the sequence. */
  public A316815() {
    super(Directions.KING, false, 0, 1, 2, 3, 4, 5, 7);
  }
}
