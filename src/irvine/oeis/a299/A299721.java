package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A299721 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 2, 3, 4, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299721 extends KingNeighborTable {

  /** Construct the sequence. */
  public A299721() {
    super(Directions.KING, true, 0, 2, 3, 4, 5, 6, 7);
  }
}
