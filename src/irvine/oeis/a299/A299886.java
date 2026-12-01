package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A299886 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 3, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299886 extends KingNeighborTable {

  /** Construct the sequence. */
  public A299886() {
    super(Directions.KING, true, 0, 1, 3, 4, 5, 7, 8);
  }
}
