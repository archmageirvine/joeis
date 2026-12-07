package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A298337 T(n,k)=Number of nXk 0..1 arrays with every element equal to 1, 2, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298337 extends KingNeighborTable {

  /** Construct the sequence. */
  public A298337() {
    super(Directions.KING, true, 1, 2, 3, 4, 6);
  }
}
