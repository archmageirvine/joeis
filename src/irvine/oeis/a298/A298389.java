package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A298389 T(n,k)=Number of nXk 0..1 arrays with every element equal to 1, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298389 extends KingNeighborTable {

  /** Construct the sequence. */
  public A298389() {
    super(Directions.KING, true, 1, 2, 3, 5, 6);
  }
}
