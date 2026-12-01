package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A299554 T(n,k)=Number of nXk 0..1 arrays with every element equal to 2, 3, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299554 extends KingNeighborTable {

  /** Construct the sequence. */
  public A299554() {
    super(Directions.KING, true, 2, 3, 4, 5, 6, 8);
  }
}
