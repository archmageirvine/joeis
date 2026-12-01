package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A305593 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 1, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305593 extends KingNeighborTable {

  /** Construct the sequence. */
  public A305593() {
    super(Directions.KING, false, 0, 1, 2, 3, 5, 6);
  }
}
