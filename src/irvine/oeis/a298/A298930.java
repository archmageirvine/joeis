package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A298930 T(n,k)=Number of nXk 0..1 arrays with every element equal to 2, 3, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298930 extends KingNeighborTable {

  /** Construct the sequence. */
  public A298930() {
    super(Directions.KING, true, 2, 3, 5, 7, 8);
  }
}
