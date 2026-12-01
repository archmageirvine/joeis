package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A297951 T(n,k)=Number of nXk 0..1 arrays with every element equal to 1, 2, 3 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297951 extends KingNeighborTable {

  /** Construct the sequence. */
  public A297951() {
    super(Directions.KING, true, 1, 2, 3, 5);
  }
}
