package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A298575 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 2, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298575 extends KingNeighborTable {

  /** Construct the sequence. */
  public A298575() {
    super(Directions.KING, true, 0, 2, 4, 5, 7);
  }
}
