package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A298589 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 3, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298589 extends KingNeighborTable {

  /** Construct the sequence. */
  public A298589() {
    super(Directions.KING, true, 0, 3, 4, 5, 7);
  }
}
