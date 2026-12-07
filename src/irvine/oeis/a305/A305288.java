package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A305288 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 1, 2, 3, 4 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305288 extends KingNeighborTable {

  /** Construct the sequence. */
  public A305288() {
    super(Directions.KING, false, 1, 2, 3, 4, 8);
  }
}
