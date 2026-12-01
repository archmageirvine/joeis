package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A298100 T(n,k)=Number of nXk 0..1 arrays with every element equal to 3, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298100 extends KingNeighborTable {

  /** Construct the sequence. */
  public A298100() {
    super(Directions.KING, true, 3, 4, 5, 6);
  }
}
