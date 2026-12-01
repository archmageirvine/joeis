package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A299458 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 2, 3, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299458 extends KingNeighborTable {

  /** Construct the sequence. */
  public A299458() {
    super(Directions.KING, true, 0, 2, 3, 5, 6, 8);
  }
}
