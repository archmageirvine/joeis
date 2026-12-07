package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A298508 T(n,k) = Number of n X k 0..1 arrays with every element equal to 0, 2, 3, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298508 extends KingNeighborTable {

  /** Construct the sequence. */
  public A298508() {
    super(Directions.KING, true, 0, 2, 3, 4, 7);
  }
}
