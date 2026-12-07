package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A300115 T(n,k)=Number of nXk 0..1 arrays with every element equal to 1, 2, 4, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300115 extends KingNeighborTable {

  /** Construct the sequence. */
  public A300115() {
    super(Directions.KING, true, 1, 2, 4, 5, 6, 7, 8);
  }
}
