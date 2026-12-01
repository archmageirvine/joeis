package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A316648 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 1, 2, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316648 extends KingNeighborTable {

  /** Construct the sequence. */
  public A316648() {
    super(Directions.KING, false, 1, 2, 4, 5, 7, 8);
  }
}
