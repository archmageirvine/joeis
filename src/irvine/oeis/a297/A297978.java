package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A297978 T(n,k)=Number of nXk 0..1 arrays with every element equal to 2, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297978 extends KingNeighborTable {

  /** Construct the sequence. */
  public A297978() {
    super(Directions.KING, true, 2, 3, 4, 5);
  }
}
