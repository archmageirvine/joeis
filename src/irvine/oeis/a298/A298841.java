package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A298841 T(n,k)=Number of nXk 0..1 arrays with every element equal to 2, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298841 extends KingNeighborTable {

  /** Construct the sequence. */
  public A298841() {
    super(Directions.KING, true, 2, 3, 4, 5, 8);
  }
}
