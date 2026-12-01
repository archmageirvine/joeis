package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A298240 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 2, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298240 extends KingNeighborTable {

  /** Construct the sequence. */
  public A298240() {
    super(Directions.KING, true, 0, 2, 3, 4, 5);
  }
}
