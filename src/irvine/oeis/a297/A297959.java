package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A297959 T(n,k)=Number of nXk 0..1 arrays with every element equal to 1, 2, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297959 extends KingNeighborTable {

  /** Construct the sequence. */
  public A297959() {
    super(Directions.KING, true, 1, 2, 4, 5);
  }
}
