package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A297943 T(n,k)=Number of nXk 0..1 arrays with every element equal to 0, 2, 3 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297943 extends KingNeighborTable {

  /** Construct the sequence. */
  public A297943() {
    super(Directions.KING, true, 0, 2, 3, 5);
  }
}
