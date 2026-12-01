package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A299015 T(n,k) = Number of n X k 0..1 arrays with every element equal to 0, 1, 2, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299015 extends KingNeighborTable {

  /** Construct the sequence. */
  public A299015() {
    super(Directions.KING, true, 0, 1, 2, 4, 5, 6);
  }
}
