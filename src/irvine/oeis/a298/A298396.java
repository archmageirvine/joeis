package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A298396 T(n,k)=Number of nXk 0..1 arrays with every element equal to 1, 2, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298396 extends KingNeighborTable {

  /** Construct the sequence. */
  public A298396() {
    super(Directions.KING, true, 1, 2, 4, 5, 6);
  }
}
