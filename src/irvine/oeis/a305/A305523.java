package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A305523 T(n,k) = Number of n X k 0..1 arrays with every element unequal to 0, 1, 2, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305523 extends KingNeighborTable {

  /** Construct the sequence. */
  public A305523() {
    super(Directions.KING, false, 0, 1, 2, 3, 4, 5);
  }
}
