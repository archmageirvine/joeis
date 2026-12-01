package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A305911 T(n,k) = Number of n X k 0..1 arrays with every element unequal to 0, 1, 2, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305911 extends KingNeighborTable {

  /** Construct the sequence. */
  public A305911() {
    super(Directions.KING, false, 0, 1, 2, 4, 5, 7);
  }
}
