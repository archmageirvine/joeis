package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A298719 T(n,k) is number of n X k 0..1 arrays with every element equal to 2, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298719 extends KingNeighborTable {

  /** Construct the sequence. */
  public A298719() {
    super(Directions.KING, true, 2, 3, 4, 6, 7);
  }
}
