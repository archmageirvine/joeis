package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A298660 T(n,k)=Number of nXk 0..1 arrays with every element equal to 1, 2, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298660 extends KingNeighborTable {

  /** Construct the sequence. */
  public A298660() {
    super(Directions.KING, true, 1, 2, 4, 6, 7);
  }
}
