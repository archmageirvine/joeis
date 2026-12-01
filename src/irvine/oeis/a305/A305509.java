package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A305509 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 2, 3, 4, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305509 extends KingNeighborTable {

  /** Construct the sequence. */
  public A305509() {
    super(Directions.KING, false, 2, 3, 4, 6, 8);
  }
}
