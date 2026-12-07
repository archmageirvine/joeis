package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A299373 T(n,k)=Number of nXk 0..1 arrays with every element equal to 1, 2, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299373 extends KingNeighborTable {

  /** Construct the sequence. */
  public A299373() {
    super(Directions.KING, true, 1, 2, 3, 4, 5, 8);
  }
}
