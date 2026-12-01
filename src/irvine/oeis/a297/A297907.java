package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A297907 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 1, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297907 extends KingNeighborTable {

  /** Construct the sequence. */
  public A297907() {
    super(Directions.KING, true, 0, 1, 3, 4);
  }
}
