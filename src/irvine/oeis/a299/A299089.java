package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A299089 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 2, 3, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299089 extends KingNeighborTable {

  /** Construct the sequence. */
  public A299089() {
    super(Directions.KING, true, 0, 1, 2, 3, 5, 7);
  }
}
