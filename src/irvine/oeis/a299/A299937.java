package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A299937 T(n,k)=Number of nXk 0..1 arrays with every element equal to 1, 2, 3, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299937 extends KingNeighborTable {

  /** Construct the sequence. */
  public A299937() {
    super(Directions.KING, true, 1, 2, 3, 4, 5, 7, 8);
  }
}
