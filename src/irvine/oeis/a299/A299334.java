package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A299334 T(n,k) = Number of n X k 0..1 arrays with every element equal to 2, 3, 4, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299334 extends KingNeighborTable {

  /** Construct the sequence. */
  public A299334() {
    super(Directions.KING, true, 2, 3, 4, 5, 6, 7);
  }
}
