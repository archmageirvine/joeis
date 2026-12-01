package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A298501 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 3, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298501 extends KingNeighborTable {

  /** Construct the sequence. */
  public A298501() {
    super(Directions.KING, true, 0, 1, 3, 4, 7);
  }
}
