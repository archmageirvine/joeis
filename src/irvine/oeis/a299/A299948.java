package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A299948 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 2, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299948 extends KingNeighborTable {

  /** Construct the sequence. */
  public A299948() {
    super(Directions.KING, true, 0, 1, 2, 4, 6, 7, 8);
  }
}
