package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A298970 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 2, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298970 extends KingNeighborTable {

  /** Construct the sequence. */
  public A298970() {
    super(Directions.KING, true, 0, 1, 2, 3, 4, 5);
  }
}
